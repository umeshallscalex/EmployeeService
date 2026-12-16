# EmployeeService

## Run with Docker Compose

Copy `.env.example` to `.env` and set a strong `DB_PASSWORD`. The `.env` file is local-only and excluded from Git. To run locally:

```sh
cp .env.example .env
docker compose up --build -d
```

Compose creates the `employee_service` database, waits for it to be ready, and starts the app. The app is available at `http://localhost:8086/EmployeeService`. PostgreSQL data persists in the `postgres_data` volume and is available from the host on port `5434` (override with `PG_HOST_PORT`).

### Connect to the database

Connect from your host with `psql` (use the password set as `DB_PASSWORD` in `.env`):

```sh
psql -h localhost -p 5434 -U postgres -d employee_service
```

Alternatively, open a `psql` prompt inside the database container:

```sh
docker compose exec db psql -U postgres -d employee_service
```

At the `psql` prompt, list tables with `\dt` (or `\dt *.*` to include other schemas). The database can be created before the app has started successfully, so an empty table list may mean the app has not created its tables yet. Check the app startup logs with `docker compose logs app`; the app uses Hibernate to update entity tables on startup. Inside the Compose network, the app connects to PostgreSQL at `db:5432`; from the host, use `localhost:5434`.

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
