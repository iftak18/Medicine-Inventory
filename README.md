# Inventory Service (Spring Boot)

Independent service for medicine catalog, stock, and audit. Aligns with HLD.

## Run locally
```bash
mvn spring-boot:run
```

## Configuration
- MySQL: set `DB_USER`, `DB_PASS`
- Flyway runs migrations from `classpath:db/migration`

## Endpoints (MVP)
- `GET /api/medicines` — list/search
- `POST /api/medicines` — create
- `GET /api/medicines/{id}` — details
- `PUT /api/medicines/{id}` — update
- `POST /api/medicines/{id}/stock` — add stock batch
- `PUT /api/stock/{stockId}/adjust?delta=10&reason=sale` — adjust quantity
- `GET /api/medicines/{id}/audit` — audit entries

## Security
- MVP uses HTTP Basic. Replace with JWT in `SecurityConfig` for production.
