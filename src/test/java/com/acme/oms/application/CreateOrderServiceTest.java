package com.acme.oms.application;

import com.acme.oms.application.commands.CreateOrderCommand;
import com.acme.oms.application.services.CreateOrderService;
import com.acme.oms.domain.DomainError;
import com.acme.oms.domain.Result;
import com.acme.oms.domain.PaymentMethod;
import com.acme.oms.domain.ports.out.CustomerPort;
import com.acme.oms.domain.ports.out.InventoryPort;
import com.acme.oms.domain.ports.out.OrderRepository;
import com.acme.oms.domain.ports.out.OutboxEventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateOrderServiceTest {

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private InventoryPort inventoryPort;
    @Mock
    private OutboxEventRepository outboxEventRepository;
    @Mock
    private CustomerPort customerPort;

    private CreateOrderService service;

    private static final String CUSTOMER_ID = "customer-123";
    private static final CustomerPort.CustomerInfo ACTIVE_CUSTOMER =
            new CustomerPort.CustomerInfo(CUSTOMER_ID, true, new BigDecimal("5000.00"));
    private static final List<InventoryPort.StockReservation> RESERVATIONS = List.of(
            new InventoryPort.StockReservation("prod-001", 2, new BigDecimal("100.00"), new BigDecimal("100.00"))
    );

    @BeforeEach
    void setUp() {
        service = new CreateOrderService(orderRepository, inventoryPort, outboxEventRepository, customerPort);
    }

    @Test
    void execute_withValidCommand_returnsOrderNumber() {
        givenNoRecentOrders();
        givenActiveCustomer();
        givenInventoryReservation();
        givenOrderSaved();
        givenOutboxSaved();

        CreateOrderCommand command = buildCommand();

        StepVerifier.create(service.execute(command))
                .assertNext(result -> {
                    assertThat(result).isInstanceOf(Result.Success.class);
                    String orderNumber = ((Result.Success<String>) result).value();
                    assertThat(orderNumber).matches("ORD-\\d{8}-\\d{5}");
                })
                .verifyComplete();

        verify(orderRepository).save(any());
        verify(outboxEventRepository).save(any());
    }

    @Test
    void execute_withFraudDetected_returnsFraudError() {
        when(orderRepository.countByCustomerIdSince(eq(CUSTOMER_ID), any(Instant.class)))
                .thenReturn(Mono.just(10L));

        CreateOrderCommand command = buildCommand();

        StepVerifier.create(service.execute(command))
                .assertNext(result -> {
                    assertThat(result).isInstanceOf(Result.Failure.class);
                    assertThat(((Result.Failure<String>) result).error())
                            .isInstanceOf(DomainError.FraudDetected.class);
                })
                .verifyComplete();
    }

    @Test
    void execute_withInactiveCustomer_returnsCustomerInactiveError() {
        givenNoRecentOrders();
        when(customerPort.findById(CUSTOMER_ID))
                .thenReturn(Mono.just(new CustomerPort.CustomerInfo(CUSTOMER_ID, false, null)));

        StepVerifier.create(service.execute(buildCommand()))
                .assertNext(result -> {
                    assertThat(result).isInstanceOf(Result.Failure.class);
                    assertThat(((Result.Failure<String>) result).error())
                            .isInstanceOf(DomainError.CustomerInactive.class);
                })
                .verifyComplete();
    }

    @Test
    void execute_withInventoryTimeout_returnsTimeoutError() {
        givenNoRecentOrders();
        givenActiveCustomer();
        when(inventoryPort.reserve(anyList(), anyString()))
                .thenReturn(Mono.never());

        StepVerifier.withVirtualTime(() -> service.execute(buildCommand()))
                .thenAwait(Duration.ofSeconds(6))
                .assertNext(result -> {
                    assertThat(result).isInstanceOf(Result.Failure.class);
                    assertThat(((Result.Failure<String>) result).error())
                            .isInstanceOf(DomainError.InventoryTimeout.class);
                })
                .verifyComplete();
    }

    @Test
    void execute_withCreditLimitExceeded_returnsCreditError() {
        givenNoRecentOrders();
        when(customerPort.findById(CUSTOMER_ID))
                .thenReturn(Mono.just(new CustomerPort.CustomerInfo(CUSTOMER_ID, true, new BigDecimal("10.00"))));
        when(inventoryPort.reserve(anyList(), anyString())).thenReturn(Mono.just(RESERVATIONS));

        CreateOrderCommand command = new CreateOrderCommand(
                CUSTOMER_ID,
                List.of(new CreateOrderCommand.Item("prod-001", 2)),
                PaymentMethod.CREDIT_30_DAYS
        );

        StepVerifier.create(service.execute(command))
                .assertNext(result -> {
                    assertThat(result).isInstanceOf(Result.Failure.class);
                    assertThat(((Result.Failure<String>) result).error())
                            .isInstanceOf(DomainError.CreditLimitExceeded.class);
                })
                .verifyComplete();
    }

    private void givenNoRecentOrders() {
        when(orderRepository.countByCustomerIdSince(eq(CUSTOMER_ID), any(Instant.class)))
                .thenReturn(Mono.just(0L));
    }

    private void givenActiveCustomer() {
        when(customerPort.findById(CUSTOMER_ID)).thenReturn(Mono.just(ACTIVE_CUSTOMER));
    }

    private void givenInventoryReservation() {
        when(inventoryPort.reserve(anyList(), anyString())).thenReturn(Mono.just(RESERVATIONS));
    }

    private void givenOrderSaved() {
        when(orderRepository.save(any())).thenAnswer(inv -> Mono.just(inv.getArgument(0)));
    }

    private void givenOutboxSaved() {
        when(outboxEventRepository.save(any())).thenReturn(Mono.empty());
    }

    private CreateOrderCommand buildCommand() {
        return new CreateOrderCommand(
                CUSTOMER_ID,
                List.of(new CreateOrderCommand.Item("prod-001", 2)),
                PaymentMethod.CARD
        );
    }
}
