# Estructura del repositorio

> Generado por Guardian Suite (FACTORY-30). Fuente: TLM.

Hexagonal Architecture with `com.acme.oms` as the root package. The core `domain` package (`src/main/java/com/acme/oms/domain/`) is pure, containing `domain/ports/{{in,out}}/` for interfaces. The `application` layer (`application/services/`) orchestrates use cases. The `infrastructure` layer (`infrastructure/{{adapters/in,adapters/out}}/`) contains adapters, with specific sub-packages like `infrastructure/adapters/out/persistence/` for JPA entities and `infrastructure/adapters/in/rest/dtos/` for REST DTOs.
