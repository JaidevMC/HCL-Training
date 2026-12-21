
package com.example.booksapi.controller;

import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.service.AuthorService;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;

import jakarta.validation.constraints.Positive;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@Tag(
        name = "Authors",
        description = "APIs for retrieving books written by authors"
)
@Validated
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // GET books by author ID
    @Operation(
            summary = "Get books by author ID",
            description = "Retrieves all books associated with a specific author ID"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Books retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid author ID"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Author not found"
            )
    })
    @GetMapping("/{id}/books")
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(

            @Parameter(
                    description = "Unique ID of the author",
                    example = "1"
            )
            @Positive(message = "Author ID must be positive")
            @PathVariable Long id) {

        return ResponseEntity.ok(
                authorService.getBooksByAuthorId(id));
    }
}