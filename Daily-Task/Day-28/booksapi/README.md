# Books REST API

## Overview
Developed a RESTful Books API using Spring Boot with in-memory storage.

## Technologies Used
- Java 21
- Spring Boot
- Spring Web
- Validation
- Maven
- Postman

## Features
- Create a book
- Retrieve all books
- Retrieve a book by ID
- Update book details
- Delete a book
- Search books by category

## REST API Endpoints

| HTTP Method | Endpoint | Description | Status Code |
|---|---|---|---|
| POST | `/api/books` | Create book | 201 Created |
| GET | `/api/books` | Get all books | 200 OK |
| GET | `/api/books/{id}` | Get book by ID | 200 OK |
| PUT | `/api/books/{id}` | Update book | 200 OK |
| DELETE | `/api/books/{id}` | Delete book | 204 No Content |
| GET | `/api/books/search?category=Programming` | Search books | 200 OK |

## Concepts Covered
- RESTful API development
- `@RestController`
- `@RequestMapping`
- `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`
- `@PathVariable`
- `@RequestParam`
- `@RequestBody`
- Request and Response DTO records
- `ResponseEntity`
- HTTP status codes
- Location header
- In-memory data storage

## Testing
All endpoints were tested using Postman.

## Storage
Books are stored temporarily using an ArrayList. Data is lost when the application restarts.

## Run the Application

```bash
mvn spring-boot:run
```

Base URL: `http://localhost:8080/api/books`

## Outcome
Successfully implemented and tested a Books REST API with CRUD operations, category-based search, DTO records, and appropriate HTTP response status codes.