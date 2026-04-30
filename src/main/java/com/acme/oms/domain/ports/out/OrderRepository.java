package com.acme.oms.domain.ports.out;

import com.acme.oms.domain.Order;
import reactor.core.publisher.Mono;

import java.time.Instant;

public interface OrderRepository {
    Mono<Order> save(Order order);
    Mono<Long> countByCustomerIdSince(String customerId, Instant since);
}
