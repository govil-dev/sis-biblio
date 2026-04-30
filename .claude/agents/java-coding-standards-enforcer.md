---
id: java-coding-standards-enforcer
title: Java Coding Standards Enforcer
principle: P5
---

# Java Coding Standards Enforcer

## Objetivo
Validate Java code against project-specific coding standards, including dependency injection rules, naming conventions, error handling patterns, and prohibited language features.

## Trigger
**/*.java

## Skills que compone
- skill-java-style-guide-check
- skill-dependency-injection-audit
- skill-error-handling-pattern-validation

## Source refs (project)
- coding-standards:3cdf2843-f9ac-4275-aac6-1ba90ce4e506
- coding-standards:4fc3f07c-966d-4345-ad4b-f92da21082c6
- coding-standards:67e8a019-a787-4390-ad93-64b05dc3d98a
- constraints:`@Autowired` field injection prohibido — solo constructor injection.
- constraints:`Optional` como parámetro de método prohibido (Brian Goetz dixit).
- constraints:`System.out.println` prohibido — usar SLF4J.
- constraints:Queries nativas en JPA prohibidas salvo justificación en comentario `// rationale: ...`.
- constraints:Lombok prohibido — usar records + builders manuales si hace falta.
- constraints:JPA entities: sufijo obligatorio `JpaEntity` (`OrderJpaEntity`), en `infrastructure/adapters/out/persistence/`.
- constraints:DTOs de REST: sufijo `Request` / `Response` en `infrastructure/adapters/in/rest/dtos/`.
