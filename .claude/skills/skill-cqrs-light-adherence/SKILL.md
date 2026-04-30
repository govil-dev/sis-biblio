---
name: skill-cqrs-light-adherence
description: "Ensure the separation of commands (mutating operations) and queries (non-mutating operations) as per the CQRS light pattern."
metadata:
  framework_principle: P5
  enforcement_mode: warn
  criticality_level: [standard]
---

# CQRS Light Adherence Check

## Objetivo
Ensure the separation of commands (mutating operations) and queries (non-mutating operations) as per the CQRS light pattern.

## Trigger
on code change

## Inputs
- Java source code files (application services, repositories)

## Procedimiento
1. Identify methods that perform data mutations (commands) and verify they return `void` or an ID.
2. Identify methods that retrieve data (queries) and confirm they do not cause any side effects or data mutations.
3. Review the naming of command and query handlers/services to reflect their intent.

## Output esperado
A list of methods that violate the CQRS light pattern, such as queries causing mutations or commands returning complex data.

## Source refs (project)
- design_patterns:cqrs-light
- design_patterns:73a7d590-a1d3-4e00-88c9-3da008fd2471
- constraint:CQRS light: comandos mutantes devuelven `void` o el ID. Queries nunca mutan.
