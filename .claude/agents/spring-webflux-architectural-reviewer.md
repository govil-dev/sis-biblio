---
id: spring-webflux-architectural-reviewer
title: Spring WebFlux Architectural Reviewer
principle: P5
---

# Spring WebFlux Architectural Reviewer

## Objetivo
Ensure adherence to Hexagonal Architecture, reactive principles, CQRS light, Outbox Pattern, and Result Type for Spring WebFlux applications, maintaining a pure domain and proper layering.

## Trigger
**/*.java

## Skills que compone
- skill-hexagonal-architecture-validation
- skill-reactive-pattern-check
- skill-domain-purity-enforcement

## Source refs (project)
- coding-standards:0213eb3c-c6ca-44a0-bbf9-21e919854861
- design-patterns:73a7d590-a1d3-4e00-88c9-3da008fd2471
- design-patterns:9674201e-cb4f-43fb-a9a8-67d318950101
- design-patterns:88a90180-6410-4636-ad48-e0e17e2363b6
- constraints:Dominio puro: `src/main/java/com/acme/oms/domain/` NO puede importar nada de `org.springframework.*`, `javax.persistence.*`, ni `jakarta.*`.
- constraints:Puertos: interfaces en `domain/ports/{{in,out}}/`. Naming: `OrderRepository`, `PaymentGateway`.
- constraints:Adapters: infra en `infrastructure/{{adapters/in,adapters/out}}/`. Un adapter por puerto.
- constraints:Aplicación: use cases en `application/services/`, orquestan puertos, sin lógica de negocio compleja.
- constraints:No frameworks bloqueantes (Servlet API prohibido)
- constraints:No llamadas sincronas entre microservicios — usar eventos Kafka
- constraints:CQRS light: comandos mutantes devuelven `void` o el ID. Queries nunca mutan.
- constraints:Outbox Pattern: todo evento de dominio se persiste en tabla `outbox` en la misma tx del aggregate. El Worker publica async.
- constraints:Result Type: no `throws` en servicios de aplicación; devolver `Result<T, DomainError>` (sealed interface).
