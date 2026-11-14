# Liquibase Integration

A small Spring Boot project built to practice database schema management with
**Liquibase** instead of Hibernate auto-DDL (`ddl-auto=none`) — every table
and seed row is defined in versioned changelogs.

## Domain

- **Country** — name, code.
- **Item** — name, price, quantity; manufactured by a `Country`.

## Changelog structure

```
db/changelog/db.changelog-master.xml
├── changes/2025-11-24-15-07-create-basic-tables.xml   → creates country, item
├── changes/2025-11-24-15-33-insert-some-countries.xml → seed data
└── changes/2025-11-24-15-37-insert-some-items.xml      → seed data
```

Each change is its own dated, included changelog file, so the schema history
is traceable change by change rather than one big script.

## API

| Resource | Endpoints |
|---|---|
| `/item` | `GET`, `GET /{id}`, `POST /create`, `PUT /{id}/update`, `DELETE /{id}/delete` |
| `/country` | CRUD, same pattern as `/item` |

## Stack

Java 21, Spring Boot 3.5, Spring Data JPA, Liquibase, MapStruct, PostgreSQL, Gradle.

## Running locally

1. Create a PostgreSQL database named `liquibase_demo` (or set `DB_NAME`).
2. Set `DB_USERNAME` / `DB_PASSWORD` if they differ from the `postgres` default.
3. Run:
   ```bash
   ./gradlew bootRun
   ```
   Liquibase applies all changelogs automatically on startup.
