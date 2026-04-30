# Coding standards

> Generado por Guardian Suite (FACTORY-30). Fuente: TLM.

Testing Standards: Minimum 80% test coverage for domain/application layers. Never mock the domain; only mock ports. Use Testcontainers for integration tests (H2 prohibited). Fixtures must be JSON in `src/test/resources/fixtures/`. [language=general] [category=inferred]
Dependency Injection & Prohibitions: Only constructor injection is allowed (`@Autowired` field injection prohibited). `Optional` as method parameter, `System.out.println`, native JPA queries (without rationale), and Lombok are prohibited. [language=general] [category=inferred]
Application Service Error Handling: Application services must not throw exceptions; instead, they must return a `Result<T, DomainError>` (sealed interface). [language=general] [category=inferred]
Naming Conventions: Classes use `PascalCase`. Domain entities have no suffix. JPA entities use `JpaEntity` suffix. REST DTOs use `Request`/`Response` suffix. Tests use `*Test.java` (unit) or `*IT.java` (integration). [language=general] [category=inferred]
Hexagonal Architecture Layering: Domain layer (`domain/`) must be pure, without framework imports. Ports are interfaces in `domain/ports/`, adapters are in `infrastructure/adapters/`. Application services (`application/services/`) orchestrate ports. [language=general] [category=inferred]
