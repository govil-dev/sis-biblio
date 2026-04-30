package com.acme.oms.domain;

import com.acme.oms.domain.Result;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

class OrderTest {

    private static final String CUSTOMER_ID = "customer-123";
    private static final BigDecimal PRICE = new BigDecimal("50.00");
    private static final BigDecimal CREDIT_LIMIT = new BigDecimal("1000.00");

    @Test
    void createOrder_withValidData_returnsSuccess() {
        List<OrderItem> items = List.of(new OrderItem("prod-1", 2, PRICE, PRICE));

        Result<Order> result = Order.create(CUSTOMER_ID, items, PaymentMethod.CARD, null);

        assertThat(result).isInstanceOf(Result.Success.class);
        Order order = ((Result.Success<Order>) result).value();
        assertThat(order.status()).isEqualTo(OrderStatus.PENDING_PAYMENT);
        assertThat(order.customerId()).isEqualTo(CUSTOMER_ID);
        assertThat(order.orderNumber().value()).matches("ORD-\\d{8}-\\d{5}");
        assertThat(order.totalAmount()).isEqualByComparingTo(new BigDecimal("100.00"));
    }

    @Test
    void createOrder_withEmptyItems_returnsInvalidOrderSizeError() {
        Result<Order> result = Order.create(CUSTOMER_ID, Collections.emptyList(), PaymentMethod.CARD, null);

        assertThat(result).isInstanceOf(Result.Failure.class);
        assertThat(((Result.Failure<Order>) result).error()).isInstanceOf(DomainError.InvalidOrderSize.class);
    }

    @Test
    void createOrder_withMoreThan50Items_returnsInvalidOrderSizeError() {
        List<OrderItem> items = IntStream.rangeClosed(1, 51)
                .mapToObj(i -> new OrderItem("prod-" + i, 1, PRICE, PRICE))
                .toList();

        Result<Order> result = Order.create(CUSTOMER_ID, items, PaymentMethod.CARD, null);

        assertThat(result).isInstanceOf(Result.Failure.class);
        assertThat(((Result.Failure<Order>) result).error()).isInstanceOf(DomainError.InvalidOrderSize.class);
    }

    @Test
    void createOrder_creditExceedsLimit_returnsCreditLimitExceededError() {
        BigDecimal highPrice = new BigDecimal("600.00");
        List<OrderItem> items = List.of(new OrderItem("prod-1", 2, highPrice, highPrice));
        BigDecimal tightLimit = new BigDecimal("500.00");

        Result<Order> result = Order.create(CUSTOMER_ID, items, PaymentMethod.CREDIT_30_DAYS, tightLimit);

        assertThat(result).isInstanceOf(Result.Failure.class);
        DomainError error = ((Result.Failure<Order>) result).error();
        assertThat(error).isInstanceOf(DomainError.CreditLimitExceeded.class);
        DomainError.CreditLimitExceeded exceeded = (DomainError.CreditLimitExceeded) error;
        assertThat(exceeded.total()).isEqualByComparingTo(new BigDecimal("1200.00"));
    }

    @Test
    void createOrder_creditExactlyAtLimit_returnsSuccess() {
        List<OrderItem> items = List.of(new OrderItem("prod-1", 2, PRICE, PRICE));

        Result<Order> result = Order.create(CUSTOMER_ID, items, PaymentMethod.CREDIT_30_DAYS, new BigDecimal("100.00"));

        assertThat(result).isInstanceOf(Result.Success.class);
    }

    @Test
    void createOrder_cardPayment_ignoresCreditLimit() {
        BigDecimal highPrice = new BigDecimal("999.00");
        List<OrderItem> items = List.of(new OrderItem("prod-1", 10, highPrice, highPrice));
        BigDecimal tightLimit = new BigDecimal("10.00");

        Result<Order> result = Order.create(CUSTOMER_ID, items, PaymentMethod.CARD, tightLimit);

        assertThat(result).isInstanceOf(Result.Success.class);
    }

    @Test
    void createOrder_withPromotion_recordsOriginalAndFinalPrice() {
        BigDecimal originalPrice = new BigDecimal("100.00");
        BigDecimal finalPrice = new BigDecimal("80.00");
        List<OrderItem> items = List.of(new OrderItem("prod-1", 1, originalPrice, finalPrice));

        Result<Order> result = Order.create(CUSTOMER_ID, items, PaymentMethod.CARD, null);

        assertThat(result).isInstanceOf(Result.Success.class);
        Order order = ((Result.Success<Order>) result).value();
        OrderItem item = order.items().get(0);
        assertThat(item.originalPrice()).isEqualByComparingTo(originalPrice);
        assertThat(item.finalPrice()).isEqualByComparingTo(finalPrice);
        assertThat(order.totalAmount()).isEqualByComparingTo(finalPrice);
    }

    @Test
    void createOrder_exactly50Items_returnsSuccess() {
        List<OrderItem> items = IntStream.rangeClosed(1, 50)
                .mapToObj(i -> new OrderItem("prod-" + i, 1, PRICE, PRICE))
                .toList();

        Result<Order> result = Order.create(CUSTOMER_ID, items, PaymentMethod.CARD, CREDIT_LIMIT);

        assertThat(result).isInstanceOf(Result.Success.class);
    }
}
