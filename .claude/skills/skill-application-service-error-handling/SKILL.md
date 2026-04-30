---
name: skill-application-service-error-handling
description: "Validate that application services return a `Result<T, DomainError>` (sealed interface) instead of throwing exceptions for business logic outcomes."
metadata:
  framework_principle: P5
  enforcement_mode: block
  criticality_level: [standard]
---

# Application Service Error Handling Review

## Objetivo
Validate that application services return a `Result<T, DomainError>` (sealed interface) instead of throwing exceptions for business logic outcomes.

## Trigger
on code change

## Inputs
- Java source code files in `application/services/`

## Procedimiento
1. Identify all public methods within `application/services/` classes.
2. Verify that these methods do not declare `throws` clauses for business exceptions.
3. Confirm that the return type of these methods is `Result<T, DomainError>` or a reactive equivalent like `Mono<Result<T, DomainError>>`.
4. Check for the proper definition and usage of the `DomainError` sealed interface.

## Output esperado
A list of application service methods that violate the `Result Type` pattern, along with suggested corrections.

## Source refs (project)
- coding_standards:application-service-error-handling
- coding_standards:4fc3f07c-966d-4345-ad4b-f92da21082c6
- design_patterns:result-type
- design_patterns:88a90180-6410-4636-ad48-e0e17e2363b6
- constraint:Result Type: no `throws` en servicios de aplicación; devolver `Result<T, DomainError>` (sealed interface).
