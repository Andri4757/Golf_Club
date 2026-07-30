# Golf Club API — QAP 4

A Spring Boot REST API for managing golf club members, tournaments, and
tournament registrations. The project follows the same feature-based structure
used in the Summer 2026 classroom example.

## Overview

This API lets a golf club:

- add and retrieve members;
- add and retrieve tournaments;
- register a member for a tournament;
- search members by name, membership type, phone number, or tournament start date;
- search tournaments by start date or location.

MySQL stores the data. Spring Data JPA handles database access, and Docker
Compose starts both the API and a local MySQL database.

## Technology

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.5 |
| Database | MySQL |
| Database access | Spring Data JPA and Hibernate |
| API documentation | Springdoc OpenAPI / Swagger UI |
| Build tool | Maven |
| Containers | Docker and Docker Compose |
| Cloud database | AWS RDS for MySQL |

## Architecture

The project uses the same three-layer architecture demonstrated in class:

```text
HTTP Request
     |
     v
Controller  -> receives the request and returns a ResponseEntity
     |
     v
Service     -> contains the application and relationship logic
     |
     v
Repository  -> uses Spring Data JPA to communicate with MySQL
```

The project is grouped by feature instead of grouping all controllers,
services, and repositories into separate global folders.

```text
com.keyin.golfclub
├── config
│   └── SwaggerConfig.java
├── member
│   ├── dto
│   │   ├── MemberRequestDto.java
│   │   └── MemberResponseDto.java
│   ├── Member.java
│   ├── MemberController.java
│   ├── MemberRepository.java
│   ├── MemberService.java
│   └── MembershipType.java
├── tournament
│   ├── dto
│   │   ├── TournamentRequestDto.java
│   │   └── TournamentResponseDto.java
│   ├── Tournament.java
│   ├── TournamentController.java
│   ├── TournamentRepository.java
│   └── TournamentService.java
└── GolfClubApplication.java
```

### Why each class exists

- `Member` and `Tournament` are JPA entities that become database tables.
- Each `Repository` extends `JpaRepository`, so standard database operations do
  not require handwritten SQL.
- Each `Service` calls its repository and contains feature logic.
- Each `Controller` maps HTTP requests to service methods.
- Request DTOs define the JSON accepted when a record is created.
- Response DTOs control the JSON returned to Postman and prevent an endless
  Member–Tournament JSON loop.
- `MembershipType` is an enum containing `ANNUAL`, `MONTHLY`, and `LIFETIME`.

## Entity relationship

Member and Tournament use a many-to-many relationship:

- one member can participate in many tournaments;
- one tournament can contain many members;
- JPA creates a join table named `tournament_members`.

`Tournament` owns the relationship using `@JoinTable`. `Member` uses
`mappedBy = "participatingMembers"` to identify the other side.

## API endpoints

### Member endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/member/add` | Add a new member |
| GET | `/api/member/getAllMembers` | Retrieve all members |
| GET | `/api/member/getMemberById/{id}` | Retrieve one member |
| GET | `/api/member/searchByName?name=Andrii` | Search by partial name |
| GET | `/api/member/searchByMembershipType?membershipType=ANNUAL` | Search by membership type |
| GET | `/api/member/searchByPhoneNumber?phoneNumber=709` | Search by partial phone number |
| GET | `/api/member/searchByTournamentStartDate?startDate=2026-08-15` | Search by tournament date |

### Tournament endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/tournament/add` | Add a new tournament |
| GET | `/api/tournament/getAllTournaments` | Retrieve all tournaments |
| GET | `/api/tournament/getTournamentById/{id}` | Retrieve one tournament |
| PUT | `/api/tournament/{tournamentId}/addMemberToTournament/{memberId}` | Register a member |
| GET | `/api/tournament/searchByStartDate?startDate=2026-08-15` | Search by start date |
| GET | `/api/tournament/searchByLocation?location=St.%20John's` | Search by location |

Dates must use `YYYY-MM-DD`. Run the registration request after creating at
least one member and one tournament.

## Example request bodies

### Add a member

```json
{
  "memberName": "Andrii Andriichuk",
  "memberAddress": "St. John's, NL",
  "memberEmailAddress": "andrii@example.com",
  "memberPhoneNumber": "709-555-0101",
  "membershipStartDate": "2026-07-28",
  "membershipType": "ANNUAL"
}
```

### Add a tournament

```json
{
  "startDate": "2026-08-15",
  "endDate": "2026-08-16",
  "location": "St. John's Golf Club",
  "entryFee": 75.00,
  "cashPrizeAmount": 1500.00
}
```

## Run with Docker

Install Docker Desktop. Open a terminal in the project folder and run:

```bash
docker compose up --build
```

The API is available at:

```text
http://localhost:8080
```

Swagger UI is available at:

```text
http://localhost:8080/swagger-ui.html
```

To stop the project:

```bash
docker compose down
```

The compose file starts:

1. a MySQL 8.4 container named `db`;
2. the Spring Boot API after the database health check succeeds.

The MySQL data is kept in the `golfclub-data` Docker volume.

## Postman testing

Import `Golf-Club-QAP4.postman_collection.json` into Postman and run its
requests from number 1 through number 11.

Capture screenshots that show:

1. the HTTP method and full URL;
2. the request JSON when applicable;
3. the status code;
4. the response body.

Also capture the terminal or Docker Desktop showing both containers running.
Place the images in the `screenshots` folder before pushing to GitHub.

## AWS RDS connection

The application reads its database configuration from environment variables:

```properties
DB_URL
DB_USERNAME
DB_PASSWORD
```

For AWS RDS:

1. create an RDS MySQL instance;
2. create or use a database named `golfclub`;
3. allow port `3306` only from the computer or AWS service running the API;
4. copy `.env.example` to `.env`;
5. enter the RDS endpoint, username, and password;
6. start the application with those environment variables.

Example URL format:

```text
jdbc:mysql://your-rds-endpoint:3306/golfclub?serverTimezone=UTC
```

Passwords and the `.env` file must not be committed to GitHub. The repository
only contains `.env.example` with placeholder values.

## Design patterns demonstrated

- Repository pattern separates database access from application logic.
- Service layer keeps business logic outside REST controllers.
- DTO pattern separates API JSON from JPA entities.
- Dependency injection connects controllers, services, and repositories.
- Feature-based packaging keeps all files for one domain feature together.

## Current limitations and honest QAP notes

- The Docker configuration and local MySQL setup are included, but Docker must
  be verified on a computer with Docker Desktop installed.
- The RDS configuration is ready, but the actual RDS instance and screenshots
  must be created in the student's AWS account.
- The API currently supports the operations required by the QAP, not complete
  update and delete CRUD operations.
- The optional GitHub workflow still requires a Docker Hub username and access
  token stored as GitHub repository secrets.

## Author

Andrii Andriichuk — Keyin College Software Development.
