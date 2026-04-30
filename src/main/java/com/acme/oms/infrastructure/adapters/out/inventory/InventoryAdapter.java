package com.acme.oms.infrastructure.adapters.out.inventory;

import com.acme.oms.domain.ports.out.InventoryPort;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.List;

@Component
public class InventoryAdapter implements InventoryPort {

    @Override
    public Mono<List<StockReservation>> reserve(List<ReservationRequest> requests, String customerId) {
        List<StockReservation> reservations = requests.stream()
                .map(r -> new StockReservation(
                        r.productId(),
                        r.quantity(),
                        new BigDecimal("100.00"),
                        new BigDecimal("100.00")
                ))
                .toList();
        return Mono.just(reservations);
    }
}
