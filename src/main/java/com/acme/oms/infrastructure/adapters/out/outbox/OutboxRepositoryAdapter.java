package com.acme.oms.infrastructure.adapters.out.outbox;

import com.acme.oms.domain.OutboxEvent;
import com.acme.oms.domain.ports.out.OutboxEventRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class OutboxRepositoryAdapter implements OutboxEventRepository {

    private final SpringDataOutboxRepository springDataOutboxRepository;

    public OutboxRepositoryAdapter(SpringDataOutboxRepository springDataOutboxRepository) {
        this.springDataOutboxRepository = springDataOutboxRepository;
    }

    @Override
    public Mono<Void> save(OutboxEvent event) {
        OutboxJpaEntity entity = new OutboxJpaEntity(
                event.id(),
                event.eventType(),
                event.aggregateId(),
                event.payload(),
                false,
                event.occurredAt()
        );
        return springDataOutboxRepository.save(entity).then();
    }
}
