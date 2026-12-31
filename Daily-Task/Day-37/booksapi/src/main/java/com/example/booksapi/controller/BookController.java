
package com.example.booksapi.controller;

import com.example.booksapi.dto.BookRequest;
import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.dto.BookPatchRequest;
import com.example.booksapi.dto.BorrowRequest;
import com.example.booksapi.dto.VersionUpdateRequest;
import com.example.booksapi.service.BookService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import org.springframework.security.access.prepost.PreAuthorize;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@Validated
@Tag(
        name = "Books",
        description = "APIs for creating, retrieving, updating and deleting books"
)
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET all books - USER and ADMIN
    @Operation(
            summary = "Get all books",
            description = "Retrieves all books available in the library"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Books retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(type = "array", implementation = BookResponse.class),
                            examples = @ExampleObject(
                                    value = """
                                            [
                                              {
                                                "id": 1,
                                                "title": "Clean Code",
                                                "author": "Robert C. Martin",
                                                "category": "Programming",
                                                "quantity": 5,
                                                "isbn": "9780132350884"
                                              }
                                            ]
                                            """
                            )
                    )
            )
    })
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping(produces = {"application/json", "application/xml"})
    public ResponseEntity<Page<BookResponse>> getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction sortDirection =
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        PageRequest pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        return ResponseEntity.ok(bookService.getBooks(pageable));
    }

    // GET book by ID - USER and ADMIN
    @Operation(
            summary = "Get book by ID",
            description = "Retrieves a specific book using its unique ID"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Book retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookResponse.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "id": 1,
                                              "title": "Clean Code",
                                              "author": "Robert C. Martin",
                                              "category": "Programming",
                                              "quantity": 5,
                                              "isbn": "9780132350884"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid book ID"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping(value = "/{id}", produces = {"application/json", "application/xml"})
    public ResponseEntity<BookResponse> getBookById(
            @Parameter(description = "Unique ID of the book", example = "1")
            @Positive(message = "Book ID must be positive")
            @PathVariable Long id) {

        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // POST create book - ADMIN only
    @Operation(
            summary = "Create a new book",
            description = "Adds a new book to the library catalogue",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Book details to create",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "title": "Clean Code",
                                              "author": "Robert C. Martin",
                                              "category": "Programming",
                                              "quantity": 5,
                                              "isbn": "9780132350884"
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Book created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookResponse.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "id": 1,
                                              "title": "Clean Code",
                                              "author": "Robert C. Martin",
                                              "category": "Programming",
                                              "quantity": 5,
                                              "isbn": "9780132350884"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid book details")
    })
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(consumes = {"application/json", "application/xml"})
    public ResponseEntity<BookResponse> createBook(
            @Valid @RequestBody BookRequest request) {

        BookResponse book = bookService.createBook(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(book.id())
                .toUri();

        return ResponseEntity.created(location).body(book);
    }

    // PUT update book - ADMIN only
    @Operation(
            summary = "Update a book",
            description = "Updates all details of an existing book using its ID",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Updated book details",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "title": "Effective Java",
                                              "author": "Joshua Bloch",
                                              "category": "Programming",
                                              "quantity": 10,
                                              "isbn": "9780134685991"
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Book updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookResponse.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "id": 1,
                                              "title": "Effective Java",
                                              "author": "Joshua Bloch",
                                              "category": "Programming",
                                              "quantity": 10,
                                              "isbn": "9780134685991"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid book details or ID"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping(value = "/{id}", consumes = {"application/json", "application/xml"})
    public ResponseEntity<BookResponse> updateBook(
            @Positive(message = "Book ID must be positive") @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {

        return ResponseEntity.ok(bookService.updateBook(id, request));
    }

    // PATCH partially update book - ADMIN only
    @Operation(
            summary = "Partially update a book",
            description = "Updates only the supplied fields of an existing book",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Fields to update",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "title": "Clean Code - Updated",
                                              "quantity": 8
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Book partially updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookResponse.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "id": 1,
                                              "title": "Clean Code - Updated",
                                              "author": "Robert C. Martin",
                                              "category": "Programming",
                                              "quantity": 8,
                                              "isbn": "9780132350884"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid book details or ID"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping(value = "/{id}", consumes = {"application/json", "application/xml"})
    public ResponseEntity<BookResponse> patchBook(
            @Positive(message = "Book ID must be positive") @PathVariable Long id,
            @Valid @RequestBody BookPatchRequest request) {

        return ResponseEntity.ok(bookService.patchBook(id, request));
    }

    // DELETE book - ADMIN only
    @Operation(
            summary = "Delete a book",
            description = "Deletes a book from the library catalogue using its ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Book deleted successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid book ID"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @Parameter(description = "Unique ID of the book to delete", example = "1")
            @Positive(message = "Book ID must be positive")
            @PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }

    // Search books by category - USER and ADMIN
    @Operation(
            summary = "Search books by category",
            description = "Retrieves all books that belong to the specified category"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Books matching the category retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(type = "array", implementation = BookResponse.class),
                            examples = @ExampleObject(
                                    value = """
                                            [
                                              {
                                                "id": 1,
                                                "title": "Clean Code",
                                                "author": "Robert C. Martin",
                                                "category": "Programming",
                                                "quantity": 5,
                                                "isbn": "9780132350884"
                                              }
                                            ]
                                            """
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Category cannot be blank")
    })
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/search")
    public ResponseEntity<List<BookResponse>> searchBooks(
            @Parameter(description = "Book category", example = "Programming")
            @NotBlank(message = "Category cannot be blank")
            @RequestParam String category) {

        return ResponseEntity.ok(bookService.searchBooks(category));
    }

    // API version 1 - USER and ADMIN
    @Operation(
            summary = "Get all books - Version 1",
            description = "Retrieves all books using the version 1 API endpoint"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Version 1 books retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(type = "array", implementation = BookResponse.class),
                            examples = @ExampleObject(
                                    value = """
                                            [
                                              {
                                                "id": 1,
                                                "title": "Clean Code",
                                                "author": "Robert C. Martin",
                                                "category": "Programming",
                                                "quantity": 5,
                                                "isbn": "9780132350884"
                                              }
                                            ]
                                            """
                            )
                    )
            )
    })
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/v1")
    public ResponseEntity<List<BookResponse>> getAllBooksV1() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // Borrow a book - USER and ADMIN
    @Operation(
            summary = "Borrow a book",
            description = "Reduces book quantity using a transactional operation"
    )
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @PostMapping("/{id}/borrow")
    public ResponseEntity<BookResponse> borrowBook(
            @Positive @PathVariable Long id,
            @Valid @RequestBody BorrowRequest request,
            @RequestParam(defaultValue = "false") boolean simulateFailure) {

        return ResponseEntity.ok(
                bookService.borrowBook(id, request, simulateFailure)
        );
    }

    // Update book version - ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/version")
    public ResponseEntity<BookResponse> updateBookWithVersion(
            @Positive @PathVariable Long id,
            @Valid @RequestBody VersionUpdateRequest request) {

        return ResponseEntity.ok(
                bookService.updateBookWithVersion(id, request)
        );
    }
}
