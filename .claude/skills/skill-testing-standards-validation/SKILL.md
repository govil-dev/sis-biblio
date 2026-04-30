---
name: skill-testing-standards-validation
description: "Verify test coverage, correct use of Testcontainers for integration tests, adherence to naming conventions, and proper fixture management."
metadata:
  framework_principle: P2
  enforcement_mode: block
  criticality_level: [standard]
---

# Testing Standards & Coverage Validation

## Objetivo
Verify test coverage, correct use of Testcontainers for integration tests, adherence to naming conventions, and proper fixture management.

## Trigger
on test run completion

## Inputs
- Test reports (e.g., JaCoCo)
- Java test source code files
- Project resource files

## Procedimiento
1. Check test reports to ensure minimum 80% code coverage for `domain/` and `application/` layers.
2. Identify integration tests (`*IT.java`) and verify they use Testcontainers instead of H2 or other in-memory databases.
3. Scan unit tests to ensure the domain layer is never mocked; only ports are mocked.
4. Verify that test fixtures are stored as JSON files in `src/test/resources/fixtures/` and loaded dynamically.
5. Confirm test files follow `*Test.java` for unit tests and `*IT.java` for integration tests.

## Output esperado
A report detailing test coverage gaps, incorrect test setup (e.g., H2 usage, domain mocking), or non-compliant fixture management.

## Source refs (project)
- coding_standards:testing-standards
- coding_standards:8c80961c-ec66-4c33-86aa-680f08fe00b8
- constraint:Coverage mínimo 80% en `domain/` y `application/`. Infraestructura sin mínimo.
- constraint:Nunca mockear el dominio. Mockear solo los puertos (`PaymentGateway`, `OrderRepository`).
- constraint:Testcontainers para todo test de integración que toque BD. H2 prohibido.
- constraint:Fixtures en `src/test/resources/fixtures/` — JSON, no hardcodeado en el test.
- constraint:Tests: `*Test.java` (unit) o `*IT.java` (integration con Testcontainers).
