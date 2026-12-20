# Library Management System

A Java/Spring Boot backend project for managing a library catalogue, genres, users, subscriptions, and related payment workflows. The repository currently contains backend code only; it does not include a web or mobile frontend.

> **Project status: work in progress.** The current default branch has not been verified as buildable. The Maven project references `com.spring:moneymanager:0.0.1-SNAPSHOT`, which is not available from the configured repositories, and application code still needs compile fixes. Some service methods and workflows are incomplete. Treat the API list below as an overview of the intended/current surface, not a production-ready contract.

## What’s in the repository

- **Book catalogue:** book and genre entities, repositories, DTOs, and REST controllers. Book lookup, update, and deletion logic is present; search and other paths are still being completed.
- **Authentication:** Spring Security and JWT components, plus login, signup, and password-reset routes. Signup and password-reset flows are incomplete.
- **Subscriptions and plans:** domain models and API/service scaffolding; several operations are unfinished.
- **Payments:** payment models, request/response types, and gateway-related scaffolding. Payment verification and end-to-end processing are not complete.

## Technology

- Java 21
- Spring Boot 4.1.1
- Spring MVC, Spring Data JPA, Spring Security, and Bean Validation
- MySQL (the current application configuration targets a local MySQL database)
- JWT utilities, Spring Mail, and a Razorpay Java dependency
- Maven Wrapper

## Requirements

- JDK 21
- MySQL available locally, or a database configuration you provide
- Git

## Getting started

1. Clone the repository and enter the project directory:

   ```bash
   git clone https://github.com/ashishgolsangi2002-stack/library-management.git
   cd library-management
   ```

2. Configure the database and mail settings in `src/main/resources/application.properties` for your environment. The checked-in configuration is intended for local development and uses MySQL on `localhost:3306`, database `librarydb`, and application port `5000`. Do not put real passwords, signing keys, or other credentials in source control.

3. Resolve the build blocker before running Maven: either make `com.spring:moneymanager:0.0.1-SNAPSHOT` available to Maven or remove that dependency if it is not required. The source also needs compile errors fixed before the application can run.

4. Once the project builds, run the application with:

   ```bash
   bash mvnw spring-boot:run
   ```

   The configured server port is `5000`.

Run the current tests with:

```bash
bash mvnw test
```

The repository currently has only a minimal Spring context-load test; it does not yet provide meaningful coverage of the API workflows. These commands are documented for when the build blocker and compile errors have been resolved.

## API overview

The API is served by the Spring Boot application. Most `/api/**` routes require authentication; selected admin routes require the `ADMIN` role. Authentication is intended to use a bearer token in the `Authorization` header. Security settings and route-level permissions still need review before deployment.

| Area | Example routes | Status |
| --- | --- | --- |
| Authentication | `POST /auth/signup`, `POST /auth/login`, `POST /auth/forgot-password`, `POST /auth/reset-password` | In progress; signup/reset are not complete |
| Books | `GET /api/books/{id}`, `GET /api/books/isbn/{isbn}`, `PUT /api/books/{id}`, `DELETE /api/books/{id}` | Partial; search route and access rules need fixes |
| Genres | `GET /api/genres`, `POST /api/genres/create`, `GET /api/genres/{genreId}` | Partial; book-count operation is unfinished |
| Subscription plans | `GET /api/subscription-plans` and admin plan routes | In progress |
| Subscriptions and payments | Controller/service scaffolding exists for subscriptions; payment service and gateway code are incomplete | In progress |

For exact request and response schemas, inspect the DTOs and request classes under `src/main/java/com/library/payload`. Routes and behavior may change while the project is under development.

## Current limitations and next steps

Before treating this as a complete or deployable system:

1. Remove or resolve the unavailable Maven dependency and fix compilation issues across the Java source.
2. Complete signup, password reset, book search, subscription lifecycle, and payment verification; avoid returning success-shaped or `null` responses for unfinished operations.
3. Replace the hard-coded JWT signing key with a securely managed secret, correct CORS configuration, and ensure write operations are restricted to the appropriate roles.
4. Move local-only configuration to environment-specific configuration, use database migrations instead of relying on schema auto-update, and configure production database/mail credentials securely.
5. Add service, controller, persistence, and security tests; add CI checks and document tested API examples.
6. Add a frontend separately if a complete end-user application is required.

## Project layout

```text
src/main/java/com/library/
├── configuration/   # Security and JWT configuration
├── controller/      # REST controllers
├── domain/          # Enums
├── exception/       # Application exceptions
├── mapper/          # Entity/DTO mapping
├── modal/           # JPA entities (package name in current source)
├── payload/         # DTOs, requests, and responses
├── repository/      # Spring Data repositories
└── service/         # Service interfaces and implementations
```

## License

No license is currently declared in the repository.
