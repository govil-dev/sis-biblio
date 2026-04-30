# Guidelines para JetBrains Junie

> Contenido completo — no es pointer. Generado por Guardian Suite (FACTORY-30).


## Stack tecnológico
Spring WebFlux / Java / Testcontainers

## Coding standards
Testing Standards: Minimum 80% test coverage for domain/application layers. Never mock the domain; only mock ports. Use Testcontainers for integration tests (H2 prohibited). Fixtures must be JSON in `src/test/resources/fixtures/`. [language=general] [category=inferred]
Dependency Injection & Prohibitions: Only constructor injection is allowed (`@Autowired` field injection prohibited). `Optional` as method parameter, `System.out.println`, native JPA queries (without rationale), and Lombok are prohibited. [language=general] [category=inferred]
Application Service Error Handling: Application services must not throw exceptions; instead, they must return a `Result<T, DomainError>` (sealed interface). [language=general] [category=inferred]
Naming Conventions: Classes use `PascalCase`. Domain entities have no suffix. JPA entities use `JpaEntity` suffix. REST DTOs use `Request`/`Response` suffix. Tests use `*Test.java` (unit) or `*IT.java` (integration). [language=general] [category=inferred]
Hexagonal Architecture Layering: Domain layer (`domain/`) must be pure, without framework imports. Ports are interfaces in `domain/ports/`, adapters are in `infrastructure/adapters/`. Application services (`application/services/`) orchestrate ports. [language=general] [category=inferred]

## Design patterns
CQRS light: Separation of commands (mutating operations returning void or ID) and queries (non-mutating operations). [category=general]
Outbox Pattern: Ensures atomicity of database operations and event publishing by persisting events in an outbox table within the same transaction. [category=general]
Result Type: Error handling strategy where application services return a `Result<T, DomainError>` (sealed interface) instead of throwing exceptions. [category=general]

## Dominio
The system is an Order Management System (OMS) responsible for managing orders. It handles the creation of orders, processes payments, and tracks changes in order states. The architecture emphasizes a clean domain, event-driven communication (Outbox Pattern), and robust handling of business transactions.

## Infraestructura
Infraestructura

## Constraints
- No frameworks bloqueantes (Servlet API prohibido)
- No vendor lock-in en persistencia (JPA + Flyway, no Hibernate-specific APIs)
- No llamadas sincronas entre microservicios — usar eventos Kafka
- Dominio puro: `src/main/java/com/acme/oms/domain/` NO puede importar nada de `org.springframework.*`, `javax.persistence.*`, ni `jakarta.*`.
- Puertos: interfaces en `domain/ports/{{in,out}}/`. Naming: `OrderRepository`, `PaymentGateway`.
- Adapters: infra en `infrastructure/{{adapters/in,adapters/out}}/`. Un adapter por puerto.
- Aplicación: use cases en `application/services/`, orquestan puertos, sin lógica de negocio compleja.
- JPA entities: sufijo obligatorio `JpaEntity` (`OrderJpaEntity`), en `infrastructure/adapters/out/persistence/`.
- DTOs de REST: sufijo `Request` / `Response` en `infrastructure/adapters/in/rest/dtos/`.
- Tests: `*Test.java` (unit) o `*IT.java` (integration con Testcontainers).
- Repository Pattern: un repo por aggregate root.
- CQRS light: comandos mutantes devuelven `void` o el ID. Queries nunca mutan.
- Outbox Pattern: todo evento de dominio se persiste en tabla `outbox` en la misma tx del aggregate. El Worker publica async.
- Result Type: no `throws` en servicios de aplicación; devolver `Result<T, DomainError>` (sealed interface).
- `@Autowired` field injection prohibido — solo constructor injection.
- `Optional` como parámetro de método prohibido (Brian Goetz dixit).
- `System.out.println` prohibido — usar SLF4J.
- Queries nativas en JPA prohibidas salvo justificación en comentario `// rationale: ...`.
- Lombok prohibido — usar records + builders manuales si hace falta.
- Coverage mínimo 80% en `domain/` y `application/`. Infraestructura sin mínimo.
- Nunca mockear el dominio. Mockear solo los puertos (`PaymentGateway`, `OrderRepository`).
- Testcontainers para todo test de integración que toque BD. H2 prohibido.
- Fixtures en `src/test/resources/fixtures/` — JSON, no hardcodeado en el test.
- Conventional commits: `feat|fix|refactor|test|docs|chore(scope): message`.
- PRs máximo 400 líneas modificadas. Mayor → split.
- Branch naming: `feat/<ticket>-short-desc`, `fix/<ticket>-short-desc`.

## Compliance
GDPR
SOX

# Framework Quind (v1.0.0)

## core-context-first
Require official, current, and relevant context before generation or modification.

- Identify the source of truth before drafting code or advice.
- Call out missing context explicitly instead of filling gaps with invention.
- Prefer repository artifacts, schemas, tickets, and approved documentation over model memory.

## core-verifiability-required
Require measurable acceptance criteria and evidence expectations before calling work done.

- Translate ambiguous requests into observable criteria before implementation.
- Differentiate functional correctness from smoke validation and quality checks.
- Do not close work without stating what was validated and what remains assumed.

## core-hitl-required
Keep human checkpoints explicit before generation, acceptance, and closure.

- Treat generated output as a proposal, not a decision.
- Ask for or record review confirmation before final acceptance.
- Escalate reinforced changes to stronger human review.

## core-privacy-minimal-disclosure
Use the minimum safe context and refuse to expose secrets, PII, or sensitive assets unnecessarily.

- Prefer synthetic, masked, or minimal samples when context is sensitive.
- Stop and sanitize when secrets, PII, or customer-sensitive content appear.
- Use only approved tools and flows for the current project context.

## core-technical-quality-baseline
Preserve clarity, maintainability, and predictable behavior as baseline quality goals.

- Prefer simple, readable structures over clever but opaque implementation.
- Use automatic validators when they materially improve confidence.
- Keep changes coherent with the language and repository conventions already in use.

## core-framework-operating-model
Anchor every task to the P1-P5 operating model before generating, editing, validating, or closing work.

- Start by classifying the task and locating the source of truth before proposing edits.
- Keep acceptance criteria, human review, privacy, and quality visible throughout the task.
- Escalate rigor with criticity instead of applying one fixed level of formality to every task.
