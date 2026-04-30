package com.acme.oms.infrastructure.adapters.out.persistence;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Table("orders")
public class OrderJpaEntity {

    @Id
    private String id;
    private String orderNumber;
    private String customerId;
    private String status;
    private String paymentMethod;
    private BigDecimal totalAmount;
    private Instant createdAt;

    @MappedCollection(idColumn = "order_id")
    private List<OrderItemJpaEntity> items;

    public OrderJpaEntity() {}

    public OrderJpaEntity(String id, String orderNumber, String customerId,
                          String status, String paymentMethod,
                          BigDecimal totalAmount, Instant createdAt,
                          List<OrderItemJpaEntity> items) {
        this.id = id;
        this.orderNumber = orderNumber;
        this.customerId = customerId;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
        this.createdAt = createdAt;
        this.items = items;
    }

    public String getId() { return id; }
    public String getOrderNumber() { return orderNumber; }
    public String getCustomerId() { return customerId; }
    public String getStatus() { return status; }
    public String getPaymentMethod() { return paymentMethod; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public Instant getCreatedAt() { return createdAt; }
    public List<OrderItemJpaEntity> getItems() { return items; }
}
