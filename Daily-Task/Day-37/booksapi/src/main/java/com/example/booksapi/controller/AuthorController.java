
package com.example.booksapi.controller;

import com.example.booksapi.dto.AuthorRequest;
import com.example.booksapi.dto.AuthorResponse;
import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.service.AuthorService;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/authors")
@Tag(
        name = "Authors",
        description = "APIs for managing authors and their books"
)
@Validated
public class AuthorController {

    private final AuthorService authorService;

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("id", "name");

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // USER and ADMIN can view all authors
    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Get all authors with pagination and sorting")
    public ResponseEntity<Page<AuthorResponse>> getAllAuthors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page must be non-negative and size must be between 1 and 100");
        }

        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sort field. Allowed fields: id, name");
        }

        Sort.Direction sortDirection =
                Sort.Direction.fromString(direction);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        return ResponseEntity.ok(
                authorService.getAllAuthors(pageable));
    }

    // USER and ADMIN can view an author
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Get author by ID")
    public ResponseEntity<AuthorResponse> getAuthorById(
            @Positive @PathVariable Long id) {

        return ResponseEntity.ok(
                authorService.getAuthorById(id));
    }

    // Only ADMIN can create an author
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new author")
    public ResponseEntity<AuthorResponse> createAuthor(
            @Valid @RequestBody AuthorRequest request) {

        AuthorResponse response = authorService.createAuthor(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Only ADMIN can update an author
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update an author")
    public ResponseEntity<AuthorResponse> updateAuthor(
            @Positive @PathVariable Long id,
            @Valid @RequestBody AuthorRequest request) {

        return ResponseEntity.ok(
                authorService.updateAuthor(id, request));
    }

    // Only ADMIN can delete an author
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete an author")
    public ResponseEntity<Void> deleteAuthor(
            @Positive @PathVariable Long id) {

        authorService.deleteAuthor(id);

        return ResponseEntity.noContent().build();
    }

    // USER and ADMIN can view books by author
    @GetMapping("/{id}/books")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Get books by author ID")
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(
            @Positive @PathVariable Long id) {

        return ResponseEntity.ok(
                authorService.getBooksByAuthorId(id));
    }
}
