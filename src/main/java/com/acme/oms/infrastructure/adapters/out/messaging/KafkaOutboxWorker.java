package com.acme.oms.infrastructure.adapters.out.messaging;

import com.acme.oms.infrastructure.adapters.out.outbox.OutboxJpaEntity;
import com.acme.oms.infrastructure.adapters.out.outbox.SpringDataOutboxRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Component
public class KafkaOutboxWorker {

    private static final Logger log = LoggerFactory.getLogger(KafkaOutboxWorker.class);
    private static final String TOPIC = "order-events";

    private final SpringDataOutboxRepository outboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaOutboxWorker(SpringDataOutboxRepository outboxRepository,
                             KafkaTemplate<String, String> kafkaTemplate) {
        this.outboxRepository = outboxRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelay = 5000)
    public void publishPendingEvents() {
        outboxRepository.findByPublishedFalse()
                .flatMap(this::publish)
                .subscribeOn(Schedulers.boundedElastic())
                .subscribe(
                        id -> log.debug("Published outbox event {}", id),
                        ex -> log.error("Outbox worker error", ex)
                );
    }

    private Mono<String> publish(OutboxJpaEntity event) {
        return Mono.fromFuture(
                        kafkaTemplate.send(TOPIC, event.getAggregateId(), event.getPayload()).toCompletableFuture())
                .flatMap(result -> {
                    event.setPublished(true);
                    return outboxRepository.save(event);
                })
                .map(OutboxJpaEntity::getId)
                .doOnError(ex -> log.error("Failed to publish event {}: {}", event.getId(), ex.getMessage()));
    }
}
