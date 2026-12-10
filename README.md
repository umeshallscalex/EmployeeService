# EmployeeService

## Run with Docker Compose

Copy `.env.example` to `.env` and set a strong `DB_PASSWORD`. The `.env` file is local-only and excluded from Git. To run locally:

```sh
cp .env.example .env
docker compose up --build -d
```

Compose creates the `employee_service` database, waits for it to be ready, and starts the app. The app is available at `http://localhost:8086/EmployeeService`. PostgreSQL data persists in the `postgres_data` volume and is available from the host on port `5434` (override with `PG_HOST_PORT`).

### Publish a multi-platform app image

Set `IMAGE_NAME` in `.env` to a registry path you can publish to, such as `ghcr.io/<your-account>/employee-service:latest`, then authenticate to that registry and publish:

```sh
docker login ghcr.io
docker compose build --push app
```

The Compose build targets both `linux/amd64` and `linux/arm64`. On another system, provide a `.env` with the same `IMAGE_NAME` and that deployment's `DB_PASSWORD`, then start the services from the published image:

```sh
docker compose pull app
docker compose up -d --no-build
```

Stop the containers with `docker compose down`. To also delete the persisted database data, run `docker compose down -v`.

Hibernate updates the entity tables on startup. Tests use an in-memory H2 database.

## Department and employee API errors

Department and employee endpoints return a consistent JSON error body for invalid requests,
missing resources, and data conflicts:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "The request is invalid.",
  "path": "/EmployeeService/deleteEmpDetails/not-a-number"
}
```

Invalid requests return `400`, missing resources return `404`, and data conflicts return `409`.
