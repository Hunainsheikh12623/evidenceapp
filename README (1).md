# 🔎 EvidenceApp — Digital Evidence & Chain-of-Custody Management System

**EvidenceApp** is a Spring Boot REST API for managing criminal case evidence and its **chain of custody** — the auditable trail of who collected, stored, transferred, and submitted physical or digital evidence throughout an investigation. It models the full lifecycle of a piece of evidence: from the moment it's logged against a case, through every custody transfer between officers, to its eventual submission in court.

Built with **Java 17**, **Spring Boot**, **Spring Data JPA**, and **MySQL**, the system enforces referential integrity across cases, evidence, officers, locations, and court submissions, and secures user passwords with **BCrypt** hashing.

---

## 📑 Table of Contents

- [Overview](#-overview)
- [Key Features](#-key-features)
- [Domain Model](#-domain-model)
- [Tech Stack](#-tech-stack)
- [Project Architecture](#-project-architecture)
- [Folder Structure](#-folder-structure)
- [Entity Reference](#-entity-reference)
- [API Reference](#-api-reference)
  - [Users](#users--apiusers)
  - [Roles](#roles--apiroles)
  - [Cases](#cases--apicases)
  - [Case Assignments](#case-assignments--apicase-assignments)
  - [Evidence](#evidence--apievidence)
  - [Evidence Status](#evidence-status--apievidence-status)
  - [Custody History](#custody-history--apicustody-history)
  - [Evidence Access Logs](#evidence-access-logs--apievidence-access-logs)
  - [Court Submissions](#court-submissions--apicourt-submissions)
  - [Locations](#locations--apilocations)
- [Security](#-security)
- [Getting Started](#-getting-started)
  - [Prerequisites](#prerequisites)
  - [1. Clone the Repository](#1-clone-the-repository)
  - [2. Configure the Database](#2-configure-the-database)
  - [3. Run the Application](#3-run-the-application)
- [Configuration](#-configuration)
- [Testing](#-testing)
- [Roadmap / Ideas for Improvement](#-roadmap--ideas-for-improvement)
- [License](#-license)

---

## 📖 Overview

Physical and digital evidence in a criminal investigation must be tracked meticulously — every hand-off, every access, and every court appearance needs to be recorded to preserve its integrity as admissible evidence. EvidenceApp digitizes that process:

1. **Officers** (`User`) log **cases**, each of which can have multiple pieces of **evidence** attached.
2. Each evidence item has a current **status** (e.g. Collected, In Lab, Released) and a current **storage location**.
3. Every time evidence changes hands, a **custody history** record is created, capturing who received it, when, and why.
4. Every time someone views or interacts with evidence, an **access log** entry is written — a full audit trail of who touched what evidence and when.
5. Officers can be **assigned** to cases, and evidence can ultimately be **submitted to a court** as part of a prosecution.

The result is an end-to-end, queryable system that can answer questions like *"who has had custody of this evidence?"*, *"which officers are assigned to this case?"*, and *"was this evidence ever submitted to court?"*.

---

## ✨ Key Features

- 🗂️ **Case management** — create, update, and search cases by title or status (`OPEN`, etc.)
- 🧾 **Evidence tracking** — log evidence against a case with description, collection date, current status, and current location
- 🔗 **Chain of custody** — immutable log of every custody transfer (evidence → officer → timestamp → remarks)
- 👮 **Case assignments** — assign one or more officers to a case, and look up assignments by case or by officer
- 📜 **Evidence access logging** — record every read/write action taken on a piece of evidence, filterable by evidence, user, or action type
- ⚖️ **Court submissions** — track when and to which court a piece of evidence was submitted
- 📍 **Location & status registries** — manage the master lists of evidence storage locations and evidence statuses
- 🔐 **Authentication** — badge-number + password login with **BCrypt**-hashed credentials
- 🛡️ **Role-based users** — each user (officer) has a `Role` (e.g. Officer, Admin, Analyst)
- 🌐 **CORS-enabled REST API** — pre-configured for a frontend served from `http://localhost:3000`
- 🔍 **Search endpoints** — keyword search across case titles, evidence descriptions, court names, and location names

---

## 🧩 Domain Model

```
User ──< CaseAssignment >── Case ──< Evidence >── CourtSubmission
  │                                      │  │
  │                                      │  └──< EvidenceStatus (current)
  │                                      │  └──< Location (current)
  │                                      │
  ├──< CustodyHistory >──────────────────┘
  └──< EvidenceAccessLog >───────────────┘

Role ──< User
```

- A **Case** can have many **Evidence** items and many **CaseAssignments** (officers assigned to it).
- Each **Evidence** item belongs to exactly one **Case**, has one current **EvidenceStatus** and one current **Location**, and can have many **CustodyHistory** entries, **EvidenceAccessLog** entries, and **CourtSubmissions**.
- Each **User** has one **Role**, and can appear as the officer on many **CaseAssignments**, **CustodyHistory** records, and **EvidenceAccessLog** entries.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 4.0.5 |
| Web | Spring Web MVC (`spring-boot-starter-webmvc`) |
| Persistence | Spring Data JPA (Hibernate) |
| Database | MySQL (`mysql-connector-j`) |
| Templating | Thymeleaf (`spring-boot-starter-thymeleaf`) — minimal landing page |
| Security | Spring Security Crypto — `BCryptPasswordEncoder` for password hashing |
| Boilerplate Reduction | Project Lombok (`@Data`, `@Builder`, `@RequiredArgsConstructor`, etc.) |
| Build Tool | Apache Maven (with Maven Wrapper `mvnw`) |
| Dev Experience | Spring Boot DevTools (hot reload) |
| Testing | Spring Boot Test, JUnit 5 |

---

## 🏗️ Project Architecture

The codebase follows a classic layered Spring Boot architecture:

```
┌───────────────────────────────┐
│   Controller Layer              │  @RestController classes exposing
│   com.project.evidenceapp.       │  REST endpoints under /api/**
│   controller                     │  (+ HomeController for "/")
└───────────────┬───────────────┘
                │
┌───────────────▼───────────────┐
│   Service Layer                  │  Interfaces (service/) +
│   com.project.evidenceapp.       │  implementations (service/impl/)
│   service / service.impl         │  — business logic, validation
└───────────────┬───────────────┘
                │
┌───────────────▼───────────────┐
│   Repository Layer               │  Spring Data JPA interfaces
│   com.project.evidenceapp.       │  extending JpaRepository, with
│   repository                     │  derived & @Query methods
└───────────────┬───────────────┘
                │
┌───────────────▼───────────────┐
│   Entity Layer                   │  JPA @Entity classes mapped to
│   com.project.evidenceapp.entity │  MySQL tables (Lombok @Data/@Builder)
└───────────────┬───────────────┘
                │
          ┌─────▼─────┐
          │   MySQL     │  Database: evidence_app
          │ (evidence_app) │  Schema managed externally
          └────────────┘
```

Cross-cutting configuration lives in `com.project.evidenceapp.config`:
- **`CorsConfig`** — enables CORS for `/api/**` from `http://localhost:3000`
- **`PasswordConfig`** — provides the `BCryptPasswordEncoder` bean used for hashing and verifying user passwords

---

## 📁 Folder Structure

```
evidenceapp-master/
├── pom.xml                          # Maven build config & dependencies
├── mvnw / mvnw.cmd                  # Maven wrapper scripts
├── src/
│   ├── main/
│   │   ├── java/com/project/evidenceapp/
│   │   │   ├── EvidenceappApplication.java   # Spring Boot entry point
│   │   │   ├── HomeController.java           # Serves "/" -> templates/index.html
│   │   │   ├── config/
│   │   │   │   ├── CorsConfig.java           # CORS policy for /api/**
│   │   │   │   └── PasswordConfig.java       # BCryptPasswordEncoder bean
│   │   │   ├── controller/                   # REST controllers (10 total)
│   │   │   │   ├── CaseController.java
│   │   │   │   ├── CaseAssignmentController.java
│   │   │   │   ├── CourtSubmissionController.java
│   │   │   │   ├── CustodyHistoryController.java
│   │   │   │   ├── EvidenceAccessLogController.java
│   │   │   │   ├── EvidenceController.java
│   │   │   │   ├── EvidenceStatusController.java
│   │   │   │   ├── LocationController.java
│   │   │   │   ├── RoleController.java
│   │   │   │   └── UserController.java
│   │   │   ├── entity/                       # JPA entities (10 total)
│   │   │   │   ├── Case.java
│   │   │   │   ├── CaseAssignment.java
│   │   │   │   ├── CourtSubmission.java
│   │   │   │   ├── CustodyHistory.java
│   │   │   │   ├── Evidence.java
│   │   │   │   ├── EvidenceAccessLog.java
│   │   │   │   ├── EvidenceStatus.java
│   │   │   │   ├── Location.java
│   │   │   │   ├── Role.java
│   │   │   │   └── User.java
│   │   │   ├── repository/                   # Spring Data JPA repositories
│   │   │   │   └── ... (one per entity)
│   │   │   └── service/                      # Service interfaces
│   │   │       ├── impl/                     # Service implementations
│   │   │       └── ... (one per entity)
│   │   └── resources/
│   │       └── application.properties        # Server, DB, and JPA config
│   └── test/
│       └── java/com/project/evidenceapp/
│           └── EvidenceappApplicationTests.java   # Spring context load test
└── .gitignore
```

---

## 🗄️ Entity Reference

| Entity | Table | Purpose | Key Fields |
|---|---|---|---|
| **User** | `users` | An officer/system user | `userId`, `name`, `badgeNumber` (unique), `password` (BCrypt hash), `role` (FK) |
| **Role** | `roles` | User role lookup | `roleId`, `roleName` (unique) |
| **Case** | `cases` | An investigation case | `caseId`, `caseTitle`, `caseDescription`, `dateOpened`, `status` (default `OPEN`) |
| **CaseAssignment** | `case_assignments` | Officer ↔ Case assignment | `assignmentId`, `caseEntity` (FK), `officer` (FK → User), `assignedDate`, `status` |
| **Evidence** | `evidence` | A single piece of evidence | `evidenceId`, `caseEntity` (FK), `description`, `dateCollected`, `status` (FK), `location` (FK) |
| **EvidenceStatus** | `evidence_status` | Status lookup (e.g. Collected, In Lab) | `statusId`, `statusName` |
| **Location** | `locations` | Storage location lookup | `locationId`, `locationName` |
| **CustodyHistory** | `custody_history` | One custody transfer event | `custodyId`, `evidence` (FK), `officer` (FK → User), `transferDate`, `remarks` |
| **EvidenceAccessLog** | `evidence_access_log` | One access/action event | `logId`, `evidence` (FK), `user` (FK), `accessTime`, `actionType` |
| **CourtSubmission** | `court_submissions` | Evidence submitted to a court | `submissionId`, `evidence` (FK), `courtName`, `submissionDate` |

All entities use Lombok's `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`, and `@Builder` for concise, boilerplate-free model classes, and `GenerationType.IDENTITY` for auto-incrementing primary keys.

---

## 🔌 API Reference

Base URL: `http://localhost:8081/api` (see [Configuration](#-configuration))

Every resource controller follows the same consistent REST pattern: `POST` to create, `GET /{id}` to fetch one, `GET` to list all, `PUT /{id}` to update, `DELETE /{id}` to remove — plus resource-specific query endpoints.

### Users — `/api/users`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users` | Create a new user (password is BCrypt-hashed automatically) |
| GET | `/api/users/{id}` | Get a user by ID |
| GET | `/api/users` | List all users |
| PUT | `/api/users/{id}` | Update a user |
| DELETE | `/api/users/{id}` | Delete a user |
| POST | `/api/users/login` | Login with `{ "badgeNumber": "...", "password": "..." }` |

### Roles — `/api/roles`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/roles` | Create a role |
| GET | `/api/roles/{id}` | Get a role by ID |
| GET | `/api/roles/name/{name}` | Get a role by name |
| GET | `/api/roles` | List all roles |
| PUT | `/api/roles/{id}` | Update a role |
| DELETE | `/api/roles/{id}` | Delete a role |

### Cases — `/api/cases`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/cases` | Create a case |
| GET | `/api/cases/{id}` | Get a case by ID |
| GET | `/api/cases` | List all cases |
| PUT | `/api/cases/{id}` | Update a case |
| DELETE | `/api/cases/{id}` | Delete a case |
| GET | `/api/cases/status/{status}` | List cases by status |
| GET | `/api/cases/search?keyword=` | Search cases by title (case-insensitive, partial match) |

### Case Assignments — `/api/case-assignments`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/case-assignments` | Assign an officer to a case |
| GET | `/api/case-assignments/{id}` | Get an assignment by ID |
| GET | `/api/case-assignments` | List all assignments |
| PUT | `/api/case-assignments/{id}` | Update an assignment |
| DELETE | `/api/case-assignments/{id}` | Delete an assignment |
| GET | `/api/case-assignments/case/{caseId}` | List assignments for a case |
| GET | `/api/case-assignments/officer/{officerId}` | List assignments for an officer |

### Evidence — `/api/evidence`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/evidence` | Log a new piece of evidence |
| GET | `/api/evidence/{id}` | Get evidence by ID |
| GET | `/api/evidence` | List all evidence |
| PUT | `/api/evidence/{id}` | Update evidence |
| DELETE | `/api/evidence/{id}` | Delete evidence |
| GET | `/api/evidence/case/{caseId}` | List evidence for a case |
| GET | `/api/evidence/status/{statusId}` | List evidence by status |
| GET | `/api/evidence/location/{locationId}` | List evidence by location |
| GET | `/api/evidence/search?keyword=` | Search evidence by description |

### Evidence Status — `/api/evidence-status`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/evidence-status` | Create a status |
| GET | `/api/evidence-status/{id}` | Get a status by ID |
| GET | `/api/evidence-status` | List all statuses |
| PUT | `/api/evidence-status/{id}` | Update a status |
| DELETE | `/api/evidence-status/{id}` | Delete a status |
| GET | `/api/evidence-status/name/{statusName}` | Get a status by name |

### Custody History — `/api/custody-history`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/custody-history` | Record a custody transfer |
| GET | `/api/custody-history/{id}` | Get a custody record by ID |
| GET | `/api/custody-history` | List all custody records |
| PUT | `/api/custody-history/{id}` | Update a custody record |
| DELETE | `/api/custody-history/{id}` | Delete a custody record |
| GET | `/api/custody-history/evidence/{evidenceId}` | Get full custody chain for a piece of evidence |
| GET | `/api/custody-history/officer/{officerId}` | Get all custody transfers handled by an officer |

### Evidence Access Logs — `/api/evidence-access-logs`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/evidence-access-logs` | Record an access/action event |
| GET | `/api/evidence-access-logs/{id}` | Get a log entry by ID |
| GET | `/api/evidence-access-logs` | List all log entries |
| PUT | `/api/evidence-access-logs/{id}` | Update a log entry |
| DELETE | `/api/evidence-access-logs/{id}` | Delete a log entry |
| GET | `/api/evidence-access-logs/evidence/{evidenceId}` | Get the full access history for a piece of evidence |
| GET | `/api/evidence-access-logs/user/{userId}` | Get all access events by a user |
| GET | `/api/evidence-access-logs/action/{actionType}` | Filter access events by action type |

### Court Submissions — `/api/court-submissions`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/court-submissions` | Record a court submission |
| GET | `/api/court-submissions/{id}` | Get a submission by ID |
| GET | `/api/court-submissions` | List all submissions |
| PUT | `/api/court-submissions/{id}` | Update a submission |
| DELETE | `/api/court-submissions/{id}` | Delete a submission |
| GET | `/api/court-submissions/evidence/{evidenceId}` | List submissions for a piece of evidence |
| GET | `/api/court-submissions/search?courtName=` | Search submissions by court name |

### Locations — `/api/locations`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/locations` | Create a location |
| GET | `/api/locations/{id}` | Get a location by ID |
| GET | `/api/locations` | List all locations |
| PUT | `/api/locations/{id}` | Update a location |
| DELETE | `/api/locations/{id}` | Delete a location |
| GET | `/api/locations/search?keyword=` | Search locations by name |

---

## 🔐 Security

- **Password hashing**: passwords are never stored in plain text. `UserServiceImpl` hashes every password with `BCryptPasswordEncoder` before persisting a new or updated user.
- **Login flow**: `POST /api/users/login` accepts a `badgeNumber` + `password` payload, looks up the user by badge number, and verifies the password using `passwordEncoder.matches()`.
- **CORS policy**: only `http://localhost:3000` is allowed to call `/api/**` (configurable in `CorsConfig`), supporting `GET`, `POST`, `PUT`, `PATCH`, and `DELETE`.
- **Unique constraints**: `badgeNumber` and `password` (hash) are enforced unique at the database level for `User`, and `roleName` is unique for `Role`.

> ⚠️ **Note:** this project does not currently implement Spring Security-based endpoint authorization (e.g. `@PreAuthorize`, JWT/session filters) — the `/login` endpoint validates credentials, but the REST endpoints themselves are not yet protected by an authentication filter chain. This would be a natural next step (see [Roadmap](#-roadmap--ideas-for-improvement)).

---

## 🚀 Getting Started

### Prerequisites
- **Java 17** (JDK)
- **Apache Maven** (or use the bundled `mvnw` / `mvnw.cmd` wrapper — no local Maven install required)
- **MySQL** server running locally (or update the connection URL to point elsewhere)

### 1. Clone the Repository
```bash
git clone https://github.com/<your-username>/evidenceapp.git
cd evidenceapp
```

### 2. Configure the Database
Create the MySQL database referenced in `application.properties`:
```sql
CREATE DATABASE evidence_app;
```
> The project uses `spring.jpa.hibernate.ddl-auto=validate`, meaning **Hibernate will not auto-create your schema** — it only validates that your tables match the entity mappings. You'll need to create the tables (`users`, `roles`, `cases`, `evidence`, `evidence_status`, `locations`, `case_assignments`, `custody_history`, `evidence_access_log`, `court_submissions`) yourself, matching the columns described in the [Entity Reference](#-entity-reference) table above, before starting the app.

Update the credentials in `src/main/resources/application.properties` to match your local MySQL setup:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/evidence_app?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=<your-mysql-password>
```

### 3. Run the Application
Using the Maven wrapper:
```bash
./mvnw spring-boot:run
```
Or on Windows:
```cmd
mvnw.cmd spring-boot:run
```

The API will start on **`http://localhost:8081`** (per the configured `server.port`).

---

## ⚙️ Configuration

`src/main/resources/application.properties`:

```properties
# Server
server.port=8081

# DataSource
spring.datasource.url=jdbc:mysql://localhost:3306/evidence_app?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=Strong@123
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
```

> 🔒 **Security tip:** the sample config above contains a placeholder database password committed to the repo. Before deploying anywhere beyond local development, move credentials out of `application.properties` and into environment variables or a secrets manager (e.g. `${DB_PASSWORD}` with `spring.datasource.password=${DB_PASSWORD}`).

---

## 🧪 Testing

The project includes a baseline Spring Boot context-load test:

```bash
./mvnw test
```

This runs `EvidenceappApplicationTests`, which verifies the full Spring application context starts up correctly (a useful smoke test to catch configuration/wiring errors). Additional unit and integration tests for the service and controller layers would be a good next step.

---

## 🗺️ Roadmap / Ideas for Improvement

- 🔐 Add full Spring Security authentication/authorization (JWT or session-based) to protect `/api/**` endpoints beyond just the `/login` check
- 🗄️ Add Flyway or Liquibase migrations to manage the database schema instead of requiring manual table creation
- 🖥️ Build out the `templates/index.html` Thymeleaf page (or replace `HomeController` with a dedicated frontend app served separately)
- ✅ Add validation annotations (`@NotNull`, `@Size`, etc.) and centralized exception handling (`@ControllerAdvice`) for cleaner error responses
- 📄 Add OpenAPI/Swagger documentation for the REST API
- 🧪 Expand test coverage with service-layer unit tests and controller-layer integration tests (`@WebMvcTest`, `@DataJpaTest`)
- 📎 Support file attachments (photos, scanned documents) for evidence records

---

## 📄 License

This project currently does not specify a license. Add a `LICENSE` file to define usage terms (MIT is a common choice for open-source projects like this).

---

*Built with ☕ Java 17, Spring Boot, and MySQL — a digital chain of custody for physical evidence.*
