# Day 34 - AI Integration with Spring Boot

## Project Overview

This project demonstrates AI-assisted development and code review using Spring Boot.

An Author Management CRUD module was developed with Spring Data JPA, DTOs, validation, pagination, sorting, and centralized exception handling.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Bean Validation
- Postman
- ChatGPT (AI-assisted code generation and review)

## Features

- Create a new author
- Retrieve all authors
- Retrieve an author by ID
- Update author details
- Delete an author
- Retrieve books by author ID
- Pagination and sorting
- Duplicate author validation
- Request validation
- Centralized exception handling
- Transaction management

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/authors` | Get all authors |
| GET | `/api/authors/{id}` | Get author by ID |
| POST | `/api/authors` | Create author |
| PUT | `/api/authors/{id}` | Update author |
| DELETE | `/api/authors/{id}` | Delete author |
| GET | `/api/authors/{id}/books` | Get books by author |

### Pagination and Sorting

Example:

`GET /api/authors?page=0&size=5&sortBy=name&direction=asc`

Supported sorting fields: `id`, `name`.

## Validation and Error Handling

- Blank author names are rejected.
- Author names cannot exceed 100 characters.
- Duplicate author names return `409 Conflict`.
- Authors with associated books cannot be deleted.
- Invalid request parameters return `400 Bad Request`.
- Missing authors return `404 Not Found`.

## Running the Project

1. Clone or download the project.
2. Open the project in IntelliJ IDEA.
3. Configure MySQL database credentials in `application.properties`.
4. Make sure the configured database exists.
5. Run the application using:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on:

`http://localhost:8080`

## AI Code Review

ChatGPT was used to assist with generating and reviewing the Author CRUD module.

Multiple issues were identified and corrected, including pagination, validation, duplicate handling, inefficient queries, REST status codes, and exception handling.

Detailed information is available in `AI-USAGE.md`.

## Testing

API endpoints were tested using Postman.

The project includes tests for CRUD operations, duplicate authors, invalid input, pagination, and deletion restrictions.

## Conclusion

This project demonstrates how AI assistance can support Spring Boot development while maintaining REST API standards, validation, database efficiency, and proper exception handling.