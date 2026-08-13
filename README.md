
# Student Management System

A simple REST API for managing students and courses, built with Spring Boot and Spring Data JPA. I put this together to practice building a clean, layered backend — proper DTOs, validation, exception handling, and basic security — instead of just throwing everything into one controller.

It runs on an in-memory H2 database by default, so you can clone it and have it running in under a minute with no external DB setup required.

## What it does

- Create, update, delete, and fetch students
- List students with pagination and sorting
- Assign a course to a student
- Look up students by course name
- Seeds a few sample courses on startup so there's data to play with right away
- Basic HTTP authentication on all endpoints (except the H2 console)
- Centralized error handling, so bad requests, missing resources, and validation failures all come back as clean, consistent JSON

## Tech stack

- Java 17
- Spring Boot 3.1
- Spring Data JPA / Hibernate
- Spring Security (HTTP Basic auth)
- H2 (in-memory database)
- Maven

## Project structure

```
src/main/java/com/example/studentmanagement
├── controller     # REST endpoints
├── service        # business logic (interface + implementation)
├── repository     # Spring Data JPA repositories
├── entity         # Student and Course JPA entities
├── dto            # request payloads with validation rules
├── exception      # custom exceptions + global exception handler
└── config         # security config and sample data initializer
```

## Getting started

### Prerequisites

- Java 17+
- Maven 3.6+

### Run it

```bash
git clone <repo-url>
cd student-management
mvn spring-boot:run
```

The app starts on `http://localhost:8080`.

Default login (HTTP Basic auth):

```
username: admin
password: password
```

You can also poke around the database directly at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:studentsdb`).

## API endpoints

| Method | Endpoint                              | Description                          |
|--------|----------------------------------------|---------------------------------------|
| POST   | `/students`                           | Create a new student                  |
| GET    | `/students`                           | Get all students (supports `page`, `size`, `sort`) |
| GET    | `/students/{id}`                      | Get a single student by ID            |
| PUT    | `/students/{id}`                      | Update a student's details            |
| DELETE | `/students/{id}`                      | Delete a student                      |
| POST   | `/students/{id}/course/{courseId}`    | Assign a course to a student          |
| GET    | `/students/by-course-name?courseName=`| Find all students enrolled in a course|

### Example: create a student

```bash
curl -u admin:password -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"name": "Riya Sharma", "age": 21, "email": "riya@example.com"}'
```

### Example: get students, sorted by name descending

```bash
curl -u admin:password "http://localhost:8080/students?page=0&size=5&sort=name,desc"
```

## Validation rules

- `name` — required
- `age` — required, must be 18 or older
- `email` — required, must be a valid email, and must be unique

Validation errors, duplicate emails, and "not found" cases all return descriptive JSON error messages instead of raw stack traces.

## Notes

- This project uses H2 for simplicity, but the entities and repositories are plain JPA, so switching to MySQL or PostgreSQL is just a matter of updating `application.properties` and adding the right driver dependency.
- Security is intentionally minimal (a single in-memory admin user) since the focus here is the API design and data layer, not a full auth system. Feel free to swap in JWT or OAuth2 if you build on top of this.

## License

Feel free to use this project for learning or as a starting point for your own work.
