# AutoLoc

REST API for managing a car rental business: agencies, employees, vehicles, equipment, maintenance, clients, reservations, contracts and payments.

Built as a university project (ESPRIT, UP Architecture des Systemes d'Information) with Spring Boot.

## Tech stack

| Area | Technology |
|------|------------|
| Language | Java 17 |
| Framework | Spring Boot 4.0.8 (Web MVC, Data JPA) |
| Database | MySQL |
| Mapping | MapStruct 1.6.3 (entity to DTO) |
| Validation | Jakarta Bean Validation |
| AOP | Spring AOP / AspectJ |
| API docs | springdoc-openapi (Swagger UI) |
| Build | Maven |
| Boilerplate | Lombok |

## Features

- CRUD endpoints for every entity.
- Vehicle assignment to an agency and to equipment (and the reverse).
- **DTOs with MapStruct**: detailed response, summary list and request objects, so entities are never exposed directly.
- **Validation** on the vehicle creation request, with readable error messages (HTTP 400).
- **Centralized error handling**: 400 (validation), 404 (not found), 409 (business rule, for example duplicate registration number).
- **Derived queries (Keywords)**: search by brand, category, price range, model keyword, status, agency, and more.
- **JPQL queries with joins**: vehicles by city, by equipment, by client, never reserved, under maintenance on a date, count per agency.
- **Aspects (Spring AOP)** on the service layer:
  - `LoggingAspect`: logs method name and arguments before, and method name after.
  - `PerformanceAspect`: measures execution time and warns above 1000 ms.
  - `ExceptionHandlingAspect`: logs exceptions thrown by services.
- **Scheduled tasks**: an `alert()` job every 15 seconds (cron) and a daily vehicle status report.

## Project structure

```
src/main/java/tn/esprit/yassinezouari4iot3/
├── Domain/          JPA entities and enums
├── Repositories/    Spring Data repositories (keywords and JPQL)
├── Services/        Service interfaces
│   └── Impls/       Service implementations
├── Web/
│   ├── Controller/  REST controllers
│   ├── DTO/         Request, response and summary DTOs
│   ├── Mapper/      MapStruct mappers
│   └── Exception/   Global exception handler and custom exceptions
└── config/          Aspects and scheduler
```

## Getting started

### Prerequisites

- JDK 17 or later
- Maven (or the included `mvnw` wrapper)
- MySQL running on `localhost:3306`

### Configuration

Edit `src/main/resources/application.properties` to match your database:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/autoloc_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=
server.port=8085
server.servlet.context-path=/api
```

The database is created automatically and the schema is updated on startup (`spring.jpa.hibernate.ddl-auto=update`).

Do not commit real passwords. For anything beyond local development, use environment variables or a separate profile.

### Run

```bash
git clone https://github.com/NotAUse/AutoLoc.git
cd AutoLoc
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`.

The API is then available at `http://localhost:8085/api`.

## API documentation

Swagger UI: `http://localhost:8085/api/swagger-ui.html`

OpenAPI JSON: `http://localhost:8085/api/v3/api-docs`

### Main vehicle endpoints (`/api/vehicules`)

| Method | Path | Description |
|--------|------|-------------|
| GET | `/vehicules` | List vehicles (summary) |
| GET | `/vehicules/{id}` | Vehicle detail with agency name and equipment |
| POST | `/vehicules` | Create a vehicle (validated, returns 201) |
| GET | `/vehicules/recherche/marque/{marque}` | Search by brand |
| GET | `/vehicules/recherche/categorie/{categorie}/statut/{statut}` | Search by category and status |
| GET | `/vehicules/recherche/tarif/{min}/{max}` | Daily rate range, sorted ascending |
| GET | `/vehicules/recherche/moins-chers` | The 3 cheapest vehicles |
| GET | `/vehicules/ville/{ville}` | Vehicles of the agencies in a city |
| GET | `/vehicules/equipement/{libelle}` | Vehicles with a given equipment |
| GET | `/vehicules/jamais-reserves` | Vehicles never reserved |
| GET | `/vehicules/maintenance/{date}` | Vehicles under maintenance on a date (`yyyy-MM-dd`) |
| GET | `/vehicules/agences/count` | Number of vehicles per agency |

The complete list is in Swagger UI.

### Example

Create a vehicle:

```http
POST /api/vehicules
Content-Type: application/json

{
  "immatriculation": "120TU1001",
  "marque": "Peugeot",
  "modele": "208",
  "categorie": "CITADINE",
  "tarifJournalier": 80,
  "agenceId": 1
}
```

Invalid request, for example a bad registration number, returns:

```json
{
  "immatriculation": "Format attendu : ex. 120TU1001"
}
```

## Domain model

`Agence` 1 — * `Vehicule` * — * `Equipement`

`Agence` 1 — * `Employe`

`Vehicule` 1 — * `Maintenance`

`Vehicule` 1 — * `Reservation` * — 1 `Client`

`Reservation` 1 — 1 `Contrat` 1 — * `Paiement`

## License

Educational project. No license specified.
