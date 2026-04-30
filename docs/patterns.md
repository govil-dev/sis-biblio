# Design patterns

> Generado por Guardian Suite (FACTORY-30). Fuente: TLM.

CQRS light: Separation of commands (mutating operations returning void or ID) and queries (non-mutating operations). [category=general]
Outbox Pattern: Ensures atomicity of database operations and event publishing by persisting events in an outbox table within the same transaction. [category=general]
Result Type: Error handling strategy where application services return a `Result<T, DomainError>` (sealed interface) instead of throwing exceptions. [category=general]
