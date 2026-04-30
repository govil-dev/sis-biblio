# Non-Functional Requirements

> Generado por Guardian Suite (FACTORY-30). Fuente: TLM.

| Atributo | Valor |
| --- | --- |
| security | {'description': 'JWT RS256, TTL 15m, refresh token 7d; PII encrypted at rest (AES-256); OWASP Top 10 — SAST obligatorio en CI'} |
| performance | {'description': 'P95 latency < 300ms on POST /orders under 1000 rps; Throughput sostenido 5000 rps por instancia'} |
| scalability | {'description': 'Horizontal: stateless API, session en Redis; max_repo_files: 2000'} |
| availability | {'description': 'SLO 99.9% mensual; RPO 15min, RTO 1h'} |
| maintainability | {'description': 'Hexagonal Architecture (Pure Domain, Ports, Adapters, Application Services); Naming Conventions (PascalCase, JpaEntity suffix, Request/Response DTOs, *Test.java/*IT.java); Mandatory Patterns (Repository, CQRS light, Outbox, Result Type); Prohibitions (@Autowired field injection, Optional as parameter, System.out.println, native JPA queries without rationale, Lombok); Testing (Min 80% coverage in domain/application, no domain mocking, Testcontainers for integration tests, fixtures in src/test/resources/fixtures/); Git & Commits (Conventional commits, PRs max 400 lines, specific branch naming)'} |
