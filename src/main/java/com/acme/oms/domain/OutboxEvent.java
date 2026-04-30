package com.acme.oms.domain;

import java.time.Instant;

public record OutboxEvent(
        String id,
        String eventType,
        String aggregateId,
        String payload,
        Instant occurredAt
) {}
