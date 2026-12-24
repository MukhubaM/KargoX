# KargoX Backend

Spring Boot modular monolith (Java 24, Spring Boot 4.1.2, PostgreSQL, Flyway).

## Run locally
1. Create the database: `CREATE DATABASE kargox;`
2. `cp .env.example .env` and set `DB_PASSWORD`
3. Start: `./mvnw spring-boot:run` (Windows: `.\mvnw.cmd spring-boot:run`)
4. Open http://localhost:8080/swagger-ui.html

## Test and build
`./mvnw test` and `./mvnw clean package` (the context test needs the database and `.env`).

## Layout
`src/main/java/kargox/platform/<module>/` with `api` (controllers, DTOs),
`application` (services, mappers), `domain` (exceptions) and
`infrastructure/persistence` (entities, repositories). Modules: identity, fleet,
booking, location, media, shared. Schema changes go in `db/migration/V<n>__name.sql`;
never edit a migration that has already been applied.
