---
name: skill-naming-conventions-compliance
description: "Ensure all classes, DTOs, and entities follow the defined naming conventions for clarity and consistency."
metadata:
  framework_principle: P5
  enforcement_mode: warn
  criticality_level: [standard]
---

# Naming Conventions Compliance Check

## Objetivo
Ensure all classes, DTOs, and entities follow the defined naming conventions for clarity and consistency.

## Trigger
on code change

## Inputs
- Java source code files

## Procedimiento
1. Verify that all classes use `PascalCase`.
2. Check that domain entities have no suffix.
3. Confirm that JPA entities use the `JpaEntity` suffix and are located in `infrastructure/adapters/out/persistence/`.
4. Validate that REST DTOs use `Request` or `Response` suffixes and are located in `infrastructure/adapters/in/rest/dtos/`.
5. Ensure test files follow `*Test.java` for unit tests and `*IT.java` for integration tests.

## Output esperado
A list of files and classes that violate the established naming conventions, with suggested corrections.

## Source refs (project)
- coding_standards:naming-conventions
- coding_standards:67e8a019-a787-4390-ad93-64b05dc3d98a
- constraint:JPA entities: sufijo obligatorio `JpaEntity` (`OrderJpaEntity`), en `infrastructure/adapters/out/persistence/`.
- constraint:DTOs de REST: sufijo `Request` / `Response` en `infrastructure/adapters/in/rest/dtos/`.
- constraint:Tests: `*Test.java` (unit) o `*IT.java` (integration con Testcontainers).
