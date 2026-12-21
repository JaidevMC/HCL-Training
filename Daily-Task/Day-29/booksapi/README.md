# Day 29 – RESTful API Development (Part 2)

## Overview
This project extends the Books REST API developed on Day 28. It demonstrates content negotiation, partial updates using PATCH, nested resources, and API versioning using Spring Boot.

## Technologies Used
- Java 21
- Spring Boot
- Spring Web
- Maven
- Jackson XML
- Postman

## Features Implemented

### 1. Content Negotiation
- Supports JSON and XML response formats.
- Uses the `Accept` header to select the response format.
- Uses `produces` and `consumes` in request mappings.
- Supports JSON and XML request bodies for POST and PUT.

### 2. PATCH – Partial Update
- Implemented PATCH to update selected book fields without replacing the entire resource.
- Unspecified fields retain their existing values.

**Endpoint:**
`PATCH /api/books/{id}`

### 3. Nested Resources
- Implemented an endpoint to retrieve books belonging to an author.

**Endpoint:**
`GET /api/authors/{id}/books`

### 4. API Versioning
- Implemented URI-based API versioning.

**Endpoint:**
`GET /api/books/v1`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get book by ID |
| POST | `/api/books` | Create a book |
| PUT | `/api/books/{id}` | Update a book |
| PATCH | `/api/books/{id}` | Partially update a book |
| DELETE | `/api/books/{id}` | Delete a book |
| GET | `/api/authors/{id}/books` | Get books by author |
| GET | `/api/books/v1` | Get all books using API version 1 |

## Testing
All endpoints were tested using Postman.

Testing included:
- JSON responses
- XML responses
- Creating and updating books
- Partial updates using PATCH
- Retrieving books by author
- API versioning

## How to Run

1. Open the project folder.
2. Run the following command:

```bash
mvn spring-boot:run
```

3. The application starts at:

`http://localhost:8080`

## Conclusion
Successfully extended the Books REST API with content negotiation, PATCH support, nested resources, and URI-based API versioning.