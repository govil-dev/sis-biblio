---
name: skill-spring-webflux-reactive-review
description: "Verify that Spring WebFlux code adheres to non-blocking principles, uses reactive types (Mono/Flux) correctly, and avoids blocking operations."
metadata:
  framework_principle: P5
  enforcement_mode: warn
  criticality_level: [standard]
---

# Spring WebFlux Reactive Code Review

## Objetivo
Verify that Spring WebFlux code adheres to non-blocking principles, uses reactive types (Mono/Flux) correctly, and avoids blocking operations.

## Trigger
on code change

## Inputs
- Java source code files (Spring WebFlux components)

## Procedimiento
1. Scan for any blocking calls within reactive pipelines (e.g., `.block()`, `Thread.sleep()`, synchronous I/O).
2. Ensure proper use of `Mono` and `Flux` for asynchronous data streams.
3. Check for correct error handling within reactive chains using operators like `onErrorResume`, `onErrorReturn`.
4. Identify any synchronous calls to external microservices and flag for Kafka event-driven alternatives.

## Output esperado
A list of identified blocking operations or incorrect reactive patterns, with suggestions for non-blocking alternatives.

## Source refs (project)
- tech_stack:0a3bd723-cce9-4046-9cbc-fbf608493d34
- infrastructure_definition:a3bb6328-553b-446c-a0a4-b434e197d48c
- constraint:No frameworks bloqueantes (Servlet API prohibido)
- constraint:No llamadas sincronas entre microservicios — usar eventos Kafka
