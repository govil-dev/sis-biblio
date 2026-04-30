package com.acme.oms.infrastructure.adapters.out.outbox;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Table("outbox_events")
public class OutboxJpaEntity {

    @Id
    private String id;
    private String eventType;
    private String aggregateId;
    private String payload;
    private boolean published;
    private Instant createdAt;

    public OutboxJpaEntity() {}

    public OutboxJpaEntity(String id, String eventType, String aggregateId,
                           String payload, boolean published, Instant createdAt) {
        this.id = id;
        this.eventType = eventType;
        this.aggregateId = aggregateId;
        this.payload = payload;
        this.published = published;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public String getEventType() { return eventType; }
    public String getAggregateId() { return aggregateId; }
    public String getPayload() { return payload; }
    public boolean isPublished() { return published; }
    public Instant getCreatedAt() { return createdAt; }
    public void setPublished(boolean published) { this.published = published; }
}
