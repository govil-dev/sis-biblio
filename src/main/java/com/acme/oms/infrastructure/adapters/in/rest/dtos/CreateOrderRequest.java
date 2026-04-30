package com.acme.oms.infrastructure.adapters.in.rest.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateOrderRequest(
        @NotEmpty @Size(min = 1, max = 50) @Valid List<OrderItemRequest> items,
        @NotNull String paymentMethod
) {
    public record OrderItemRequest(
            @NotNull String productId,
            @NotNull @jakarta.validation.constraints.Min(1) Integer quantity
    ) {}
}
