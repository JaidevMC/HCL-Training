# Day 30 - Validation and Error Handling

## Assignment Objective

This project builds on the Day-29 Books API and adds Jakarta Bean Validation,
custom ISBN-10/ISBN-13 validation, and consistent Spring `ProblemDetail`
error responses. Existing JSON/XML content negotiation, PATCH updates,
nested author-book endpoints, and API versioning remain available.

## Technologies

- Java 21
- Spring Boot 4.2
- Spring Web
- Maven
- Jakarta Bean Validation
- `spring-boot-starter-validation`
- Jackson XML
- Postman

## Validation

The request DTOs are `BookRequest` and `BookPatchRequest`.

- `@NotBlank` rejects empty title, author, category, and ISBN values.
- `@NotNull` requires a quantity in a full create/update request.
- `@Size` limits text fields to meaningful maximum lengths.
- `@Positive` requires quantities to be greater than zero.
- `@ValidIsbn` validates ISBN-10 and ISBN-13 checksums.
- PATCH fields are optional, but a provided field is validated.

`@Email`, `@Future`, and `@PositiveOrZero` are not used because the current
request DTOs have no email, future-date, or zero-allowed numeric fields.

All controller request bodies use `@Valid`. Path variables and request
parameters use `@Validated` with `@Positive` or `@NotBlank`.

## Custom ISBN Validator

`@ValidIsbn` is implemented by `IsbnValidator`.

- It normalizes permitted hyphens and spaces.
- ISBN-10 must contain nine digits plus a digit or `X`.
- ISBN-13 must contain 13 digits.
- ISBN-10 checks the weighted checksum modulo 11.
- ISBN-13 checks the alternating 1/3 checksum modulo 10.
- Null and blank values are left to `@NotBlank`/`@NotNull`.
- Invalid formats and checksum failures produce the message:
  `ISBN must be a valid ISBN-10 or ISBN-13`.

## Global Exception Handling

`GlobalExceptionHandler` uses `@RestControllerAdvice` and Spring
`ProblemDetail` responses.

- `MethodArgumentNotValidException` returns 400 with all `fieldErrors`.
- `ConstraintViolationException` returns 400 for invalid path/request parameters.
- `ResourceNotFoundException` returns 404.
- `ConflictException` returns 409.
- Malformed JSON returns 400.
- Unexpected exceptions return 500 with a generic message.

Error responses do not expose stack traces or internal implementation details.
The `instance` property contains the request path.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get a book |
| POST | `/api/books` | Create a book |
| PUT | `/api/books/{id}` | Replace a book |
| PATCH | `/api/books/{id}` | Partially update a book |
| DELETE | `/api/books/{id}` | Delete a book |
| GET | `/api/books/search?category=Programming` | Search by category |
| GET | `/api/authors/{id}/books` | Get books for an author |
| GET | `/api/books/v1` | Get all books using API version 1 |

JSON and XML response negotiation remains available for the book endpoints.

## Valid Request Samples

Create a book:

```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Programming",
  "quantity": 5,
  "isbn": "978-0-306-40615-7"
}
```

Valid ISBN-10:

```json
{
  "title": "The Pragmatic Programmer",
  "author": "Andrew Hunt",
  "category": "Programming",
  "quantity": 3,
  "isbn": "0-306 40615-2"
}
```

PATCH an existing book:

```json
{
  "quantity": 8
}
```

## Validation Error Response

```json
{
  "type": "about:blank",
  "title": "Validation Failed",
  "status": 400,
  "detail": "Please correct the invalid fields",
  "instance": "/api/books",
  "fieldErrors": [
    {
      "field": "title",
      "message": "Title is required"
    },
    {
      "field": "quantity",
      "message": "Quantity must be greater than zero"
    }
  ]
}
```

Additional samples are in [`error-samples/`](./error-samples).

## HTTP Status Codes

| Status | Meaning |
|---|---|
| 201 | Book created |
| 400 | Invalid request body or request parameter |
| 404 | Resource not found |
| 409 | Resource conflict |
| 500 | Unexpected server error |

## Run and Test

From the `booksapi` directory:

```bash
mvn spring-boot:run
```

The application starts at `http://localhost:8080`.

Run all tests:

```bash
mvn test
```

The test suite covers valid creation, empty title/author, negative quantity,
invalid ISBN format/checksum, valid ISBN-10/ISBN-13, missing-book 404,
and grouped field errors.
