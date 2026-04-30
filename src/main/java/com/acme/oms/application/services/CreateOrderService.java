package com.acme.oms.application.services;

import com.acme.oms.domain.Result;
import com.acme.oms.application.commands.CreateOrderCommand;
import com.acme.oms.domain.DomainError;
import com.acme.oms.domain.Order;
import com.acme.oms.domain.OrderItem;
import com.acme.oms.domain.OutboxEvent;
import com.acme.oms.domain.ports.in.CreateOrderUseCase;
import com.acme.oms.domain.ports.out.CustomerPort;
import com.acme.oms.domain.ports.out.InventoryPort;
import com.acme.oms.domain.ports.out.OrderRepository;
import com.acme.oms.domain.ports.out.OutboxEventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeoutException;

@Service
public class CreateOrderService implements CreateOrderUseCase {

    private static final Logger log = LoggerFactory.getLogger(CreateOrderService.class);
    private static final int MAX_ORDERS_PER_HOUR = 10;
    private static final Duration INVENTORY_TIMEOUT = Duration.ofSeconds(5);

    private final OrderRepository orderRepository;
    private final InventoryPort inventoryPort;
    private final OutboxEventRepository outboxEventRepository;
    private final CustomerPort customerPort;

    public CreateOrderService(OrderRepository orderRepository,
                              InventoryPort inventoryPort,
                              OutboxEventRepository outboxEventRepository,
                              CustomerPort customerPort) {
        this.orderRepository = orderRepository;
        this.inventoryPort = inventoryPort;
        this.outboxEventRepository = outboxEventRepository;
        this.customerPort = customerPort;
    }

    @Override
    @Transactional
    public Mono<Result<String>> execute(CreateOrderCommand command) {
        Instant oneHourAgo = Instant.now().minus(1, ChronoUnit.HOURS);

        return orderRepository.countByCustomerIdSince(command.customerId(), oneHourAgo)
                .flatMap(count -> {
                    if (count >= MAX_ORDERS_PER_HOUR) {
                        log.warn("Fraud detected for customer {}: {} orders in last hour",
                                command.customerId(), count);
                        return Mono.just(Result.<String>failure(new DomainError.FraudDetected()));
                    }
                    return resolveCustomerAndCreateOrder(command);
                });
    }

    private Mono<Result<String>> resolveCustomerAndCreateOrder(CreateOrderCommand command) {
        return customerPort.findById(command.customerId())
                .flatMap(customer -> {
                    if (!customer.active()) {
                        return Mono.just(Result.<String>failure(new DomainError.CustomerInactive()));
                    }
                    List<InventoryPort.ReservationRequest> requests = command.items().stream()
                            .map(i -> new InventoryPort.ReservationRequest(i.productId(), i.quantity()))
                            .toList();

                    return inventoryPort.reserve(requests, command.customerId())
                            .timeout(INVENTORY_TIMEOUT)
                            .flatMap(reservations -> buildAndPersistOrder(command, reservations, customer))
                            .onErrorResume(TimeoutException.class, ex -> {
                                log.error("Inventory service timeout for customer {}", command.customerId());
                                return Mono.just(Result.failure(new DomainError.InventoryTimeout()));
                            });
                });
    }

    private Mono<Result<String>> buildAndPersistOrder(CreateOrderCommand command,
                                                      List<InventoryPort.StockReservation> reservations,
                                                      CustomerPort.CustomerInfo customer) {
        List<OrderItem> items = reservations.stream()
                .map(r -> new OrderItem(r.productId(), r.quantity(), r.originalPrice(), r.finalPrice()))
                .toList();

        Result<Order> orderResult = Order.create(
                command.customerId(), items, command.paymentMethod(), customer.creditLimit());

        if (orderResult instanceof Result.Failure<Order> failure) {
            return Mono.just(Result.failure(failure.error()));
        }

        Order order = ((Result.Success<Order>) orderResult).value();
        OutboxEvent event = new OutboxEvent(
                UUID.randomUUID().toString(),
                "OrderCreatedEvent",
                order.id(),
                buildPayload(order),
                Instant.now()
        );

        return orderRepository.save(order)
                .flatMap(saved -> outboxEventRepository.save(event)
                        .thenReturn(Result.<String>success(saved.orderNumber().value())));
    }

    private String buildPayload(Order order) {
        return """
                {"orderId":"%s","orderNumber":"%s","customerId":"%s","totalAmount":"%s"}"""
                .formatted(order.id(), order.orderNumber().value(),
                        order.customerId(), order.totalAmount());
    }
}
