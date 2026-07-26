# Resume Builder — Backend

REST API backend for the Resume Builder application, built with Java and Spring Boot. Handles user authentication and CRUD operations for all resume sections (Personal Info, Professional Summary, Work Experience, Education, Skills, Projects, Certifications).

This project is part of a full-stack internship build, originally scoped as MERN (MongoDB, Express, React, Node) but adapted to use **Java + Spring Boot + MySQL** for the backend instead of Node/Express/MongoDB.

## Tech Stack

- **Java 21**
- **Spring Boot 4.1.0**
- **Spring MVC** — REST API layer
- **Spring Data JPA + Hibernate** — ORM / database access
- **Spring Security + JWT** — authentication and route protection
- **MySQL** — relational database
- **Maven** — build and dependency management
- **Lombok** — boilerplate reduction (getters/setters via `@Data`)

## Project Structure

```
src/main/java/com/resumebuilder/backend/
├── config/           # Security, CORS, and JWT configuration
│   ├── CorsConfig.java
│   ├── JwtFilter.java
│   ├── JwtUtil.java
│   └── SecurityConfig.java
├── controller/        # REST controllers (API endpoints)
├── model/              # JPA entities
├── repository/     # Spring Data JPA repositories
└── service/           # Business logic layer
```

## Getting Started

### Prerequisites
- Java 21
- Maven (or use the included `mvnw` wrapper)
- MySQL Server running locally

### Setup
1. Clone the repository:
   ```bash
   git clone https://github.com/mohan-raja-k/resume-builder-backend.git
   cd resume-builder-backend
   ```
2. Create a MySQL database:
   ```sql
   CREATE DATABASE resume_builder_db;
   ```
3. Configure `src/main/resources/application.properties` with your local MySQL credentials (URL, username, password).
4. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
5. The API will be available at `http://localhost:8080`

## Authentication

This API uses **JWT (JSON Web Token)** authentication.

1. Register a user via `/api/users/register`
2. Log in via `/api/users/login` to receive a JWT token
3. Include the token on all subsequent requests to protected endpoints:
   ```
   Authorization: Bearer <token>
   ```

Passwords are hashed using **BCrypt** before being stored — plaintext passwords are never persisted.

## API Endpoints

### Auth — `/api/users`
| Method | Endpoint | Description | Auth Required |
|---|---|---|---|
| POST | `/api/users/register` | Register a new user | No |
| POST | `/api/users/login` | Log in, returns JWT token | No |
| GET | `/api/users/findByMail` | Find user by email | Yes |

### Personal Info — `/api/personal_info`
| Method | Endpoint | Description | Auth Required |
|---|---|---|---|
| POST | `/api/personal_info/create` | Create personal info record | Yes |
| GET | `/api/personal_info/all` | Get all personal info records | Yes |

### Other Resume Sections
The following modules follow the same general REST pattern as Personal Info (create/retrieve endpoints scoped to the authenticated user):

- **Professional Summary** — `/api/professional_summary`
- **Work Experience** — `/api/work_experience`
- **Education** — `/api/education`
- **Skills** — `/api/skills`
- **Projects** — `/api/projects`
- **Certifications** — `/api/certifications`

> Refer to each controller class for the exact endpoint paths and request/response shapes.

## CORS

Cross-origin requests from the frontend (`http://localhost:5173`) are explicitly allowed via `CorsConfig.java` for all endpoints under `/api/**`.

## Related Repositories

- Frontend: [resume-builder-frontend](https://github.com/mohan-raja-k/resume-builder-frontend)

## Roadmap Context

This backend is Stage 1 (Resume Builder module) of a larger multi-stage internship platform build:

1. **Stage 1** — Resume Builder + Blog *(in progress)*
2. **Stage 2** — Job Board
3. **Stage 3** — LMS + Aptitude System
4. **Stage 4** — Coding Platform (team-based)
