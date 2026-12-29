
# Day 34 - AI Integration (Spring Boot)

## 1. AI Tool Used

- Tool: ChatGPT
- Purpose: Generate and review the Author CRUD module.
- Note: ChatGPT was used instead of GitHub Copilot for code generation and review.

## 2. Module Developed

Author Management CRUD API.

Endpoints:
- GET /api/authors
- GET /api/authors/{id}
- POST /api/authors
- PUT /api/authors/{id}
- DELETE /api/authors/{id}
- GET /api/authors/{id}/books

## 3. AI Prompt Used

Generate a complete Author CRUD module for a Spring Boot application using Spring Data JPA.

Requirements:
- Use DTOs for requests and responses.
- Use constructor injection.
- Add input validation.
- Follow REST API conventions.
- Implement pagination and sorting.
- Handle missing resources and duplicate authors.
- Use appropriate HTTP status codes.
- Add transactional service methods.
- Preserve the existing Author-Book relationship.

## 4. Issues Identified and Fixed

| No. | Issue identified | Fix applied |
|---|---|---|
| 1 | Author listing used synthetic IDs instead of database IDs. | Used AuthorRepository and actual JPA entities. |
| 2 | Author listing did not support pagination. | Added Pageable and Page responses. |
| 3 | Duplicate author names were not properly prevented. | Added duplicate-name checks. |
| 4 | Request validation was missing for the new CRUD operations. | Added @Valid, @NotBlank and @Size. |
| 5 | Books-by-author filtering loaded all books into memory. | Added findByAuthor_Id repository query. |
| 6 | Deleting an author could affect associated books. | Added a conflict check before deletion. |
| 7 | Invalid pagination parameters could produce incorrect server errors. | Added IllegalArgumentException handling with HTTP 400. |
| 8 | Duplicate-author errors were not handled correctly by the global exception handler. | Added ResponseStatusException handling. |
| 9 | CRUD operations did not have appropriate REST response handling. | Added 201 Created, 200 OK and 204 No Content responses. |

## 5. Validation and Testing

The following tests were performed:

- Create an author successfully.
- Retrieve all authors.
- Retrieve an author by ID.
- Update an author.
- Delete an author without associated books.
- Reject duplicate author names with 409 Conflict.
- Reject deletion of an author with associated books using 409 Conflict.
- Reject blank author names using 400 Bad Request.
- Reject invalid pagination parameters using 400 Bad Request.

## 6. Code Review Checklist

- [x] DTOs used instead of exposing entities.
- [x] Constructor injection used.
- [x] Request validation implemented.
- [x] RESTful resource URLs used.
- [x] Appropriate HTTP status codes returned.
- [x] Pagination and sorting implemented.
- [x] Transaction management used.
- [x] Exception handling implemented.
- [x] Database queries optimized for author-based book retrieval.
- [x] Associated books protected from accidental author deletion.

## 7. Conclusion

The Author CRUD module was developed with AI assistance and reviewed for REST API conventions, validation, database efficiency, transaction management and exception handling.

Identified issues were corrected and API behavior was verified using Postman.
