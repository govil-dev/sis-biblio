package com.acme.oms.domain.ports.out;

import com.acme.oms.domain.OutboxEvent;
import reactor.core.publisher.Mono;

public interface OutboxEventRepository {
    Mono<Void> save(OutboxEvent event);
}
