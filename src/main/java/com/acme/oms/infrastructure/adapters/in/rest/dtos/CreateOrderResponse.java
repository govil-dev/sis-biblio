package com.acme.oms.infrastructure.adapters.in.rest.dtos;

public record CreateOrderResponse(
        String orderNumber,
        String status
) {}
