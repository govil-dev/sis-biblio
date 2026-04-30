package com.acme.oms.infrastructure.adapters.out.persistence;

import com.acme.oms.domain.Order;
import com.acme.oms.domain.OrderItem;
import com.acme.oms.domain.OrderNumber;
import com.acme.oms.domain.OrderStatus;
import com.acme.oms.domain.PaymentMethod;
import com.acme.oms.domain.ports.out.OrderRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.List;

@Component
public class OrderRepositoryAdapter implements OrderRepository {

    private final SpringDataOrderRepository springDataOrderRepository;

    public OrderRepositoryAdapter(SpringDataOrderRepository springDataOrderRepository) {
        this.springDataOrderRepository = springDataOrderRepository;
    }

    @Override
    public Mono<Order> save(Order order) {
        OrderJpaEntity entity = toEntity(order);
        return springDataOrderRepository.save(entity).map(this::toDomain);
    }

    @Override
    public Mono<Long> countByCustomerIdSince(String customerId, Instant since) {
        return springDataOrderRepository.countByCustomerIdAndCreatedAtGreaterThanEqual(customerId, since);
    }

    private OrderJpaEntity toEntity(Order order) {
        List<OrderItemJpaEntity> itemEntities = order.items().stream()
                .map(i -> new OrderItemJpaEntity(i.productId(), i.quantity(), i.originalPrice(), i.finalPrice()))
                .toList();
        return new OrderJpaEntity(
                order.id(),
                order.orderNumber().value(),
                order.customerId(),
                order.status().name(),
                order.paymentMethod().name(),
                order.totalAmount(),
                order.createdAt(),
                itemEntities
        );
    }

    private Order toDomain(OrderJpaEntity entity) {
        List<OrderItem> items = entity.getItems().stream()
                .map(i -> new OrderItem(i.getProductId(), i.getQuantity(), i.getOriginalPrice(), i.getFinalPrice()))
                .toList();
        return Order.reconstitute(
                entity.getId(),
                OrderNumber.of(entity.getOrderNumber()),
                entity.getCustomerId(),
                items,
                OrderStatus.valueOf(entity.getStatus()),
                PaymentMethod.valueOf(entity.getPaymentMethod()),
                entity.getTotalAmount(),
                entity.getCreatedAt()
        );
    }
}
