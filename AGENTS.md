# AGENTS.md

> Compact agent context. Detalles completos en `docs/`. Generado por Guardian Suite (FACTORY-30).

**Stack**: Spring WebFlux / Java / Testcontainers

<architecture-constraints>
## Dominio
The system is an Order Management System (OMS) responsible for managing orders. It handles the creation of orders, processes payments, and tracks changes in order states. The architecture emphasizes…

_Detalle: [`docs/architecture.md`](docs/architecture.md)._
</architecture-constraints>

<framework-rules>
## Working contract
1. **Empezar**: invocá la MCP tool `tlm_start_use_case(project_code, use_case_id)` para marcar el UC como `in_progress`.
2. **Escribir**: respetá `docs/standards.md`, `docs/patterns.md` y `docs/constraints.md` (cuando exista). Tras cada Edit/Write llamá `tlm_record_ai_attributions` (ver sección AI Attribution).
3. **Cerrar**: cuando termines, invocá `tlm_finish_use_case(project_code, use_case_id, files_touched, ai_attributions)`.

## Estándares clave (top-5)
- Testing Standards: Minimum 80% test coverage for domain/application layers. Never mock the domain; o…
- Dependency Injection & Prohibitions: Only constructor injection is allowed (`@Autowired` field injec…
- Application Service Error Handling: Application services must not throw exceptions; instead, they mu…
- Naming Conventions: Classes use `PascalCase`. Domain entities have no suffix. JPA entities use `JpaE…
- Hexagonal Architecture Layering: Domain layer (`domain/`) must be pure, without framework imports. P…

_Listado completo: [`docs/standards.md`](docs/standards.md)._

## Patrones clave (top-5)
- CQRS light: Separation of commands (mutating operations returning void or ID) and queries (non-mutat…
- Outbox Pattern: Ensures atomicity of database operations and event publishing by persisting events i…
- Result Type: Error handling strategy where application services return a `Result<T, DomainError>` (s…

_Listado completo: [`docs/patterns.md`](docs/patterns.md)._
</framework-rules>

<quality-gate>
## Quality gate
Governance score mínimo **60/100**. Validar con `agentic check`.
</quality-gate>

## AI Attribution via MCP

Después de cada Edit/Write significativo a código, llamá la MCP tool `tlm_record_ai_attributions` con `project_code="OMS-JAVA-HEX"`. Header: `X-API-Key` (obtené con `agentic mcp-key --print`).

```json
{
  "project_code": "OMS-JAVA-HEX",
  "commit_sha": null,
  "attributions": [
    {
      "file_path": "src/foo.py", "line_start": 12, "line_end": 14,
      "generator": "claude-code", "model": "claude-opus-4-7"
    }
  ]
}
```

Schema completo y notas en [`docs/attribution.md`](docs/attribution.md).

## Pointers
Documentos referenciados:
- [`docs/standards.md`](docs/standards.md)
- [`docs/patterns.md`](docs/patterns.md)
- [`docs/architecture.md`](docs/architecture.md)
- [`docs/structure.md`](docs/structure.md)
- [`docs/nfr.md`](docs/nfr.md)
- [`docs/constraints.md`](docs/constraints.md)
- [`docs/compliance.md`](docs/compliance.md)
- [`docs/environments.md`](docs/environments.md)
