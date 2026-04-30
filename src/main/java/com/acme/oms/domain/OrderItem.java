package com.acme.oms.domain;

import java.math.BigDecimal;

public record OrderItem(
        String productId,
        int quantity,
        BigDecimal originalPrice,
        BigDecimal finalPrice
) {
    public BigDecimal lineTotal() {
        return finalPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
