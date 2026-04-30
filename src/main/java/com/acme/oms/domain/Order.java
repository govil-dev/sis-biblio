package com.acme.oms.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class Order {

    private final String id;
    private final OrderNumber orderNumber;
    private final String customerId;
    private final List<OrderItem> items;
    private final OrderStatus status;
    private final PaymentMethod paymentMethod;
    private final BigDecimal totalAmount;
    private final Instant createdAt;

    private Order(String id, OrderNumber orderNumber, String customerId,
                  List<OrderItem> items, OrderStatus status,
                  PaymentMethod paymentMethod, BigDecimal totalAmount, Instant createdAt) {
        this.id = id;
        this.orderNumber = orderNumber;
        this.customerId = customerId;
        this.items = items;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
        this.createdAt = createdAt;
    }

    public static Result<Order> create(String customerId, List<OrderItem> items,
                                       PaymentMethod paymentMethod, BigDecimal customerCreditLimit) {
        if (items == null || items.isEmpty() || items.size() > 50) {
            int size = items == null ? 0 : items.size();
            return Result.failure(new DomainError.InvalidOrderSize(size));
        }

        BigDecimal total = items.stream()
                .map(OrderItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (paymentMethod == PaymentMethod.CREDIT_30_DAYS && customerCreditLimit != null
                && total.compareTo(customerCreditLimit) > 0) {
            return Result.failure(new DomainError.CreditLimitExceeded(total, customerCreditLimit));
        }

        Order order = new Order(
                UUID.randomUUID().toString(),
                OrderNumber.generate(),
                customerId,
                List.copyOf(items),
                OrderStatus.PENDING_PAYMENT,
                paymentMethod,
                total,
                Instant.now()
        );
        return Result.success(order);
    }

    public static Order reconstitute(String id, OrderNumber orderNumber, String customerId,
                                     List<OrderItem> items, OrderStatus status,
                                     PaymentMethod paymentMethod, BigDecimal totalAmount,
                                     Instant createdAt) {
        return new Order(id, orderNumber, customerId, items, status, paymentMethod, totalAmount, createdAt);
    }

    public String id() { return id; }
    public OrderNumber orderNumber() { return orderNumber; }
    public String customerId() { return customerId; }
    public List<OrderItem> items() { return items; }
    public OrderStatus status() { return status; }
    public PaymentMethod paymentMethod() { return paymentMethod; }
    public BigDecimal totalAmount() { return totalAmount; }
    public Instant createdAt() { return createdAt; }
}
