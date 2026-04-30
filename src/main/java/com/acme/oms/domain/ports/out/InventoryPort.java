package com.acme.oms.domain.ports.out;

import java.math.BigDecimal;
import java.util.List;

import reactor.core.publisher.Mono;

public interface InventoryPort {

    Mono<List<StockReservation>> reserve(List<ReservationRequest> requests, String customerId);

    record ReservationRequest(String productId, int quantity) {}

    record StockReservation(String productId, int quantity, BigDecimal originalPrice, BigDecimal finalPrice) {}
}
