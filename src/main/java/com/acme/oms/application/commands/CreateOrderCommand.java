package com.acme.oms.application.commands;

import com.acme.oms.domain.PaymentMethod;

import java.util.List;

public record CreateOrderCommand(
        String customerId,
        List<Item> items,
        PaymentMethod paymentMethod
) {
    public record Item(String productId, int quantity) {}
}
