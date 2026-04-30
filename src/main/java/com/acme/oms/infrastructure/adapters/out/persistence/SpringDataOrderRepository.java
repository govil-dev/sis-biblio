package com.acme.oms.infrastructure.adapters.out.persistence;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

import java.time.Instant;

public interface SpringDataOrderRepository extends ReactiveCrudRepository<OrderJpaEntity, String> {

    Mono<Long> countByCustomerIdAndCreatedAtGreaterThanEqual(String customerId, Instant since);

    Mono<OrderJpaEntity> findByOrderNumber(String orderNumber);
}
