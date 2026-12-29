# Books API – Spring Boot REST Application

## 1. Project Overview

Books API is a Spring Boot RESTful web application developed as part of HCL Training.

The application provides REST APIs for managing books and authors. It uses Spring Data JPA for database operations and MySQL for data persistence.

## 2. Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Swagger / OpenAPI
- JUnit 5
- Mockito

## 3. Features

- Book CRUD operations.
- Author CRUD operations.
- Book and Author entity relationships.
- Pagination and sorting.
- Request validation.
- Centralized exception handling.
- Transaction management using `@Transactional`.
- Optimistic locking using `@Version`.
- Swagger API documentation.

## 4. Project Structure

```text
booksapi/
├── src/
│   ├── main/
│   │   ├── java/com/example/booksapi/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/booksapi/
├── docs/
│   ├── sprint-3-review.md
│   ├── sprint-3-retrospective.md
│   └── sprint-4-backlog.md
├── screenshots/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
└── README.md
```

## 5. Prerequisites

Install the following:

- Java 21
- Maven (or use the included Maven Wrapper)
- MySQL
- Git

## 6. Database Configuration

Create your MySQL database using the database name configured for this project.

Update `src/main/resources/application.properties` with your database connection details.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/YOUR_DATABASE_NAME
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Set `DB_USERNAME` and `DB_PASSWORD` as environment variables before starting the application.

Do not commit real database passwords to GitHub.

## 7. How to Run the Application

Clone your repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate to the project folder:

```bash
cd booksapi
```

Run the application on Windows:

```bash
mvnw.cmd spring-boot:run
```

The application runs on the configured server port. The default Spring Boot port is 8080.

## 8. Swagger API Documentation

Open Swagger UI:

http://localhost:8080/swagger-ui/index.html

Use Swagger UI to explore and test the available Book and Author endpoints.

## 9. Running Automated Tests

Run all tests:

```bash
mvnw.cmd test
```

Run the complete Maven verification:

```bash
mvnw.cmd clean verify
```

## 10. Exception Handling

The application uses centralized exception handling to return meaningful HTTP responses.

Examples:

- 400 – Bad Request
- 404 – Not Found
- 409 – Conflict
- 500 – Internal Server Error

The actual status depends on the specific error and exception handler.

## 11. Sprint 3 Review

Sprint 3 includes:

- Swagger API demonstration.
- Book and Author endpoint testing.
- Database relationship demonstration.
- Validation and exception handling demonstration.
- Review of automated test results.
- Sprint retrospective.

Refer to the `docs/` folder for review notes and the Sprint 4 backlog.

## 12. Screenshots

Swagger and testing evidence is stored in the `screenshots/` folder.

## 13. Author

Developed as part of HCL Training.