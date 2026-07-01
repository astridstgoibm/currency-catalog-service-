# currency-catalog-service

Microservicio Spring Boot que expone el catálogo de monedas ISO 4217 consultando una base de datos MongoDB.

## Tecnologías

| Capa | Tecnología |
|---|---|
| Framework | Spring Boot 3.2.5 |
| Lenguaje | Java 17 |
| Base de datos | MongoDB (Spring Data MongoDB) |
| Documentación | Springdoc OpenAPI / Swagger UI |
| Build | Maven 3.x |

## Estructura del proyecto

```
currency-catalog-service/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/scotiabank/bcs/currencycatalog/
    │   │   ├── CurrencyCatalogApplication.java       ← Main
    │   │   ├── config/
    │   │   │   ├── DataLoader.java                   ← Semilla inicial MongoDB
    │   │   │   └── OpenApiConfig.java                ← Swagger / Bearer JWT
    │   │   ├── controller/
    │   │   │   └── CurrencyCatalogController.java    ← GET /currencies
    │   │   ├── domain/
    │   │   │   └── Currency.java                     ← Documento MongoDB
    │   │   ├── dto/
    │   │   │   ├── CurrencyCollectionResponse.java
    │   │   │   ├── CurrencyDto.java
    │   │   │   ├── ErrorResponse.java
    │   │   │   └── PaginationDto.java
    │   │   ├── exception/
    │   │   │   └── GlobalExceptionHandler.java
    │   │   ├── repository/
    │   │   │   └── CurrencyRepository.java
    │   │   └── service/
    │   │       └── CurrencyService.java
    │   └── resources/
    │       └── application.yml
    └── test/
        └── java/com/scotiabank/bcs/currencycatalog/
            └── CurrencyCatalogIntegrationTest.java
```

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| `GET` | `/api/v1/reference-data/currency-catalog/currencies` | Catálogo completo o filtrado |

### Query params

| Parámetro | Tipo | Requerido | Descripción |
|---|---|---|---|
| `country_code` | string (2 mayúsculas) | No | Filtra por país ISO 3166-1 alpha-2 |
| `page` | integer | No | Número de página (base 1, default 1) |
| `page_size` | integer | No | Registros por página (default 20, máx 1000) |

### Ejemplo de respuesta `200`

```json
{
  "data": [
    {
      "currency_code": "MXN",
      "country_code": "MX",
      "country_name": "Mexico",
      "currency_name": "Mexican Peso"
    }
  ],
  "pagination": {
    "page": 1,
    "page_size": 20,
    "total_records": 1
  }
}
```

## Configuración MongoDB

Variable de entorno `MONGO_URI` (default: `mongodb://localhost:27017/currency_catalog_db`).

```yaml
# application.yml
spring:
  data:
    mongodb:
      uri: ${MONGO_URI:mongodb://localhost:27017/currency_catalog_db}
```

## Ejecución local

```bash
# 1. Levanta MongoDB con Docker
docker run -d -p 27017:27017 --name mongo-catalog mongo:7

# 2. Compila y arranca
cd currency-catalog-service
mvn spring-boot:run
```

La app estará disponible en:
- API: `http://localhost:8080/api/v1/reference-data/currency-catalog/currencies`
- Swagger UI: `http://localhost:8080/api/v1/reference-data/swagger-ui.html`

## Tests

```bash
mvn test
```

Los tests de integración usan MongoDB embebido (Flapdoodle) — no requieren instancia externa.

## Seguridad

El contrato requiere Bearer JWT (`Authorization: Bearer <token>`).  
La validación del token **no está implementada** en este servicio; se asume que un API Gateway o filtro upstream (ej. Spring Cloud Gateway) valida el JWT antes de enrutar la petición.
