---
name: skill-data-privacy-logging-review
description: "Identify and flag potential Personally Identifiable Information (PII) exposure in logs, events, or API responses, ensuring compliance with GDPR and SOX."
metadata:
  framework_principle: P4
  enforcement_mode: block
  criticality_level: [standard]
---

# Data Privacy and Logging Review

## Objetivo
Identify and flag potential Personally Identifiable Information (PII) exposure in logs, events, or API responses, ensuring compliance with GDPR and SOX.

## Trigger
on code change

## Inputs
- Java source code files
- Configuration files (logging, Kafka schemas)
- API documentation

## Procedimiento
1. Scan logging statements (using SLF4J) for direct logging of PII or sensitive data.
2. Review Kafka event payloads for inclusion of unnecessary PII.
3. Examine API response DTOs to ensure minimal disclosure of sensitive customer data.
4. Verify that `System.out.println` is not used, as it bypasses structured logging and potential PII masking.

## Output esperado
A report detailing instances of potential PII exposure in logs, events, or API responses, with recommendations for redaction or anonymization.

## Source refs (project)
- compliance_requirements:GDPR
- compliance_requirements:SOX
- constraint:`System.out.println` prohibido — usar SLF4J.
