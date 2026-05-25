# transactions-api

A Spring Boot REST API for managing financial transactions. The service exposes
HTTP endpoints backed by a relational database — H2 for local development and
PostgreSQL for production-like environments — and uses Bean Validation to
enforce request payload constraints.

## Tech stack

- Java 21
- Spring Boot 4.0.6 (Web MVC, Validation)
- H2 (in-memory, dev) / PostgreSQL (runtime)
- Lombok
- Maven (via the bundled `mvnw` wrapper)

## Package structure

The application code lives under `com.agileactors.transaction_api`, organized
in a standard layered Spring Boot layout:

```
src/
├── main/
│   ├── java/com/agileactors/transaction_api/
│   │   ├── config/                          # Spring configuration beans
│   │   ├── controller/                      # REST controllers (HTTP layer)
│   │   ├── service/                         # Business logic
│   │   ├── repository/                      # Spring Data repositories
│   │   ├── entity/                          # JPA entities (persistence model)
│   │   ├── dto/                             # Request/response payloads
│   │   ├── mapper/                          # Entity ↔ DTO mappers
│   │   └── exception/                       # Custom exceptions & handlers
│   └── resources/
└── test/
```

## Prerequisites

- JDK 21 installed and on `PATH` (verify with `java -version`)
- No need to install Maven — use the included wrapper (`./mvnw`)

## Running locally

From the project root:

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080` by default.

The H2 console is available at `http://localhost:8080/h2-console` while the app
is running with the in-memory database.

## Building

```bash
./mvnw clean package
```

The runnable jar is produced under `target/`. To run it directly:

```bash
java -jar target/transaction-api-0.0.1-SNAPSHOT.jar
```

## Running the tests

```bash
./mvnw test
```

## Configuration

Default configuration lives in `src/main/resources/application.yaml`. To point
the app at PostgreSQL instead of H2, override the datasource properties via
environment variables or an external `application.yaml`, for example:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/transactions
    username: postgres
    password: postgres
```
