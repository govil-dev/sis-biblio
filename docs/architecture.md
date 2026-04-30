# Arquitectura

_Proyecto: **OMS-JAVA-HEX** · Stack: **Spring WebFlux / Java / Testcontainers**_

## Diagrama C4 — Context

```mermaid
flowchart LR
    User([Usuario]) --> System[OMS-JAVA-HEX\njava / spring-boot]
    System --> DB[(Base de datos)]
```

## Dominio
The system is an Order Management System (OMS) responsible for managing orders. It handles the creation of orders, processes payments, and tracks changes in order states. The architecture emphasizes a clean domain, event-driven communication (Outbox Pattern), and robust handling of business transactions.

## Infraestructura
Infraestructura

> Actualizar con: `agentic context --full` tras cambios en el TLM.
