# Constraints

> Generado por Guardian Suite (FACTORY-30). Fuente: TLM.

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
