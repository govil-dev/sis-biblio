---
id: test-verifiability-guardian
title: Test Verifiability Guardian
principle: P2
---

# Test Verifiability Guardian

## Objetivo
Ensure comprehensive test coverage, correct usage of Testcontainers for integration tests, adherence to mocking policies, and proper management of test fixtures to guarantee verifiability.

## Trigger
**/src/test/**/*.java, **/src/test/resources/fixtures/**/*.json

## Skills que compone
- skill-test-coverage-analyzer
- skill-testcontainers-usage-validator
- skill-mocking-policy-enforcer
- skill-fixture-management-check

## Source refs (project)
- coding-standards:8c80961c-ec66-4c33-86aa-680f08fe00b8
- constraints:Coverage mínimo 80% en `domain/` y `application/`. Infraestructura sin mínimo.
- constraints:Nunca mockear el dominio. Mockear solo los puertos (`PaymentGateway`, `OrderRepository`).
- constraints:Testcontainers para todo test de integración que toque BD. H2 prohibido.
- constraints:Fixtures en `src/test/resources/fixtures/` — JSON, no hardcodeado en el test.
- constraints:Tests: `*Test.java` (unit) o `*IT.java` (integration con Testcontainers).
