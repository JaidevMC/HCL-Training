package com.example.booksapi.controller;

import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.service.AuthorService;

import jakarta.validation.constraints.Positive;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@Validated
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // GET books by author ID
    @GetMapping("/{id}/books")
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(
            @Positive(message = "Author ID must be positive") @PathVariable Long id) {

        return ResponseEntity.ok(
                authorService.getBooksByAuthorId(id));
    }
}