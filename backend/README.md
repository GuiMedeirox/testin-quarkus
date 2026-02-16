# Backend (Quarkus)

API REST para listar vagas e receber candidaturas.

## Tecnologias

- Java 17
- Quarkus 3
- REST + Jackson
- Hibernate Validator
- SmallRye OpenAPI

## Rodar em dev

```bash
./mvnw quarkus:dev
```

## Endpoints

- `GET /api/health`
- `GET /api/jobs`
- `GET /api/candidates`
- `POST /api/candidates`
- Swagger UI: `/q/swagger-ui`

## Testes

```bash
./mvnw test
```
