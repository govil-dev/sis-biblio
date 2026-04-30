---
name: skill-dependency-injection-prohibitions
description: "Ensure that only constructor injection is used for dependencies and prohibit specific language features and practices as defined in coding standards."
metadata:
  framework_principle: P5
  enforcement_mode: block
  criticality_level: [standard]
---

# Dependency Injection & Prohibitions Enforcement

## Objetivo
Ensure that only constructor injection is used for dependencies and prohibit specific language features and practices as defined in coding standards.

## Trigger
on code change

## Inputs
- Java source code files

## Procedimiento
1. Scan Java files for `@Autowired` annotations on fields and flag them.
2. Check for `Optional` as a method parameter in any public or protected method signatures.
3. Detect occurrences of `System.out.println` and suggest replacement with SLF4J logging.
4. Identify usage of Lombok annotations and flag for removal.
5. Review native JPA queries for the presence of a `// rationale: ...` comment.

## Output esperado
A report listing all violations of dependency injection rules and prohibited language features.

## Source refs (project)
- coding_standards:dependency-injection--prohibitions
- coding_standards:3cdf2843-f9ac-4275-aac6-1ba90ce4e506
- constraint:`@Autowired` field injection prohibido — solo constructor injection.
- constraint:`Optional` como parámetro de método prohibido (Brian Goetz dixit).
- constraint:`System.out.println` prohibido — usar SLF4J.
- constraint:Lombok prohibido — usar records + builders manuales si hace falta.
- constraint:Queries nativas en JPA prohibidas salvo justificación en comentario `// rationale: ...`.
