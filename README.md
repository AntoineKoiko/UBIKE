# SULVLO

A bike-sharing REST API built with Java 17, Jersey and an embedded Jetty server. It was developed as a team project for the GLO-4003 course (Université Laval).

Users create an account, buy a pass, pay for it, then lease and return bikes at stations. Station maintenance and bike inventory routes are also exposed.

## Features

- **Accounts**: registration, login and account details
- **Passes and orders**: browse passes, order a pass, pay the order
- **Payments**: create and look up payment information
- **Stations**: list stations, check bike availability, mark a station as needing repair or as working again
- **Leases**: authorize a lease, lease a bike, return a bike
- **Trips**: trip history, trip details and usage statistics
- **Bike inventory**: add or remove bikes in batches (maintenance)

## Tech stack

| Area | Technology |
|------|------------|
| Language | Java 17 |
| REST | Jersey 3.1 (JAX-RS), Bean Validation |
| Server | Embedded Jetty |
| JSON | Jackson |
| Build | Maven (multi-module) |
| Tests | JUnit 5, Mockito, REST Assured (integration tests) |
| CI | GitHub Actions (build and tests on every pull request) |

## Architecture

The project is a Maven multi-module build. Beyond the application itself, the team wrote two small reusable libraries instead of using a framework:

| Module | Role |
|--------|------|
| `sulvlo` | The application: domain code organized by feature (`account`, `pass`, `payment`, `station`, `bike`, `trip`, `user`, ...) with `api`, `service`, `domain` and `infra` layers |
| `injection` | A custom dependency-injection container (`@Component`, `@Autowired`, `@InjectionFactory`) and a Jetty/Jersey resource registrar. See [injection/README.md](injection/README.md) |
| `exception` | Maps exceptions to consistent JSON error responses. See [exception/README.md](exception/README.md) |
| `config` | Builds the HTTP server configuration from the environment. See [config/README.md](config/README.md) |

Design documents (C4 diagrams and class diagram) are in [docs/](docs/).

## Getting started

### Prerequisites

- JDK 17 or later
- Maven
- Optional: IntelliJ IDEA, and Postman to try the API

### Build

```
mvn clean install
```

### Run

After the build, start the server from the project root:

```
java -jar sulvlo/target/application.jar
```

You can also run the `main` method of `SulvloApp`
(`sulvlo/src/main/java/ca/ulaval/glo4003/sulvlo/app/SulvloApp.java`) from your IDE. The server starts on
`http://localhost:8080`.

### Try it

> All accounts and credentials in this repository (`accounts.json`, the Postman collection, the tests) are fictional demo data. The seeded technician account is `TECHA` / `tech@tech.com` / `pwd`.

All routes are under `http://localhost:8080/api`. Import `GLO-4003 Sulvlo.postman_collection.json` into Postman for ready-made requests. The main routes are:

| Resource | Routes |
|----------|--------|
| Accounts | `POST /accounts/create`, `POST /accounts/{accountId}/login`, `GET /accounts/{accountId}` |
| Passes | `GET /passes` |
| Orders | `POST /order/pass:add`, `POST /order:pay` |
| Payments | `POST /payments/create`, `GET /payments`, `GET /payments/{paymentInfoNumber}` |
| Stations | `GET /stations`, `GET /stations/{stationNumber}`, `GET /stations/{stationNumber}/bikeRack`, `POST /stations/{stationNumber}/mark:repair`, `POST /stations/{stationNumber}/mark:ok` |
| Leases | `GET /user/lease:authorize`, `POST /user/bike:lease`, `POST /user/bike:return` |
| Bike maintenance | `POST /user/bikes:add`, `POST /user/bikes:remove` |
| Trips | `GET /trips`, `GET /trips/{tripNumber}`, `GET /trips/stats` |

The `*Resource.java` classes in `sulvlo/src/main/java/.../api/` are the source of truth for the routes.

## Development

- Code style: import `style/intelijiCheckStyle.xml` into your IntelliJ checkstyle settings.
- Tests: unit tests run with `mvn test`. Integration tests (`*IT`) run during `mvn verify` (204 unit tests and 31 integration tests).
- Terms: passes are tied to the academic terms listed in `sulvlo/src/main/resources/sessions.json`. A pass is only valid during its term, so add new terms there when they run out. The integration tests freeze the date with the `sulvlo.term.fixed-date` system property, so they do not depend on today's date.

## Context

This was a course project done by a team of students at Université Laval.

## License

Released under the [MIT License](LICENSE).
