---
name: skill-hexagonal-architecture-validation
description: "Ensure strict adherence to Hexagonal Architecture principles, specifically domain purity, correct placement of ports and adapters, and package structure."
metadata:
  framework_principle: P5
  enforcement_mode: block
  criticality_level: [standard]
---

# Hexagonal Architecture Layering Validation

## Objetivo
Ensure strict adherence to Hexagonal Architecture principles, specifically domain purity, correct placement of ports and adapters, and package structure.

## Trigger
on code change

## Inputs
- Java source code files
- Project package structure

## Procedimiento
1. Verify that the `domain/` package contains no framework-specific imports (e.g., Spring, JPA, Jakarta).
2. Confirm that ports are defined as interfaces within `domain/ports/{{in,out}}/`.
3. Check that adapters are located in `infrastructure/{{adapters/in,adapters/out}}/` and implement the corresponding ports.
4. Validate that application services in `application/services/` orchestrate ports without containing complex business logic.

## Output esperado
A report detailing any violations of Hexagonal Architecture layering, including specific file paths and import statements.

## Source refs (project)
- coding_standards:hexagonal-architecture-layering
- coding_standards:0213eb3c-c6ca-44a0-bbf9-21e919854861
- constraint:Dominio puro: `src/main/java/com/acme/oms/domain/` NO puede importar nada de `org.springframework.*`, `javax.persistence.*`, ni `jakarta.*`.
- constraint:Puertos: interfaces en `domain/ports/{{in,out}}/`. Naming: `OrderRepository`, `PaymentGateway`.
- constraint:Adapters: infra en `infrastructure/{{adapters/in,adapters/out}}/`. Un adapter por puerto.
