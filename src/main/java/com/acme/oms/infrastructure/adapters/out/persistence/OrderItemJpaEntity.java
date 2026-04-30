package com.acme.oms.infrastructure.adapters.out.persistence;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Table("order_items")
public class OrderItemJpaEntity {

    @Id
    private String id;
    private String productId;
    private int quantity;
    private BigDecimal originalPrice;
    private BigDecimal finalPrice;

    public OrderItemJpaEntity() {}

    public OrderItemJpaEntity(String productId, int quantity,
                              BigDecimal originalPrice, BigDecimal finalPrice) {
        this.id = UUID.randomUUID().toString();
        this.productId = productId;
        this.quantity = quantity;
        this.originalPrice = originalPrice;
        this.finalPrice = finalPrice;
    }

    public String getId() { return id; }
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public BigDecimal getOriginalPrice() { return originalPrice; }
    public BigDecimal getFinalPrice() { return finalPrice; }
}
