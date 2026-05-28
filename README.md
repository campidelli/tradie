# Tradie Backend

Tradie is a modular monolith backend using Spring Boot 4, Spring Modulith, REST APIs, and PostgreSQL.

## Stack

- Java 21
- Maven Wrapper
- Spring Boot 4.0.6
- Spring Modulith
- Spring Web MVC
- Spring Data JPA + Flyway
- PostgreSQL

## Module Layout

Bounded contexts are represented as top-level modulith modules under `com.tradie`:

- `identity`
- `quotes`
- `jobs`
- `scheduling`
- `invoicing`
- `payments`
- `notifications`

Each context can evolve with `api`, `application`, `domain`, and `infrastructure` subpackages.

## Quick Start

1. Start PostgreSQL:

	```bash
	docker compose up -d
	```

2. Run the app:

	```bash
	./mvnw spring-boot:run
	```

3. Run tests:

	```bash
	./mvnw test
	```

## Environment Variables

Copy `.env.example` and adjust values as needed:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Initial Endpoints

- `POST /api/quotes` - create a quote
- `GET /api/quotes` - list quotes
- `PATCH /api/quotes/{quoteId}/accept` - accept a quote
- `GET /api/jobs` - list jobs

Accepting a quote publishes a domain event consumed by the jobs module to create a job projection.
