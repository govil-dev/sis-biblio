package com.acme.oms.infrastructure.adapters.out.outbox;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface SpringDataOutboxRepository extends ReactiveCrudRepository<OutboxJpaEntity, String> {

    Flux<OutboxJpaEntity> findByPublishedFalse();
}
