---
name: skill-outbox-pattern-implementation-review
description: "Verify the correct implementation of the Outbox Pattern to ensure atomicity of database operations and event publishing."
metadata:
  framework_principle: P5
  enforcement_mode: block
  criticality_level: [standard]
---

# Outbox Pattern Implementation Review

## Objetivo
Verify the correct implementation of the Outbox Pattern to ensure atomicity of database operations and event publishing.

## Trigger
on code change

## Inputs
- Java source code (persistence layer, event publishing logic)
- Database schema (outbox table)
- Kafka producer configuration

## Procedimiento
1. Check that domain events are persisted to an `outbox` table within the same database transaction as the aggregate root changes.
2. Verify the presence and configuration of a separate worker process responsible for asynchronously publishing events from the `outbox` table to Kafka.
3. Ensure that events are marked as published in the `outbox` table only after successful delivery to Kafka.
4. Review the event payload structure for consistency and completeness, including order ID, reason, commission, refunded amount, and timestamp for 'OrderCancelled' events.

## Output esperado
A report on the Outbox Pattern implementation, highlighting any deviations from atomic transaction guarantees or asynchronous publishing.

## Source refs (project)
- design_patterns:outbox-pattern
- design_patterns:9674201e-cb4f-43fb-a9a8-67d318950101
- constraint:Outbox Pattern: todo evento de dominio se persiste en tabla `outbox` en la misma tx del aggregate. El Worker publica async.
- infrastructure_definition:a3bb6328-553b-446c-a0a4-b434e197d48c
- domain_definition:use_case:567a057d-dd1a-4a83-b29b-f79b1d4337d7
