
package com.example.booksapi.controller;

import com.example.booksapi.dto.BookRequest;
import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.service.BookService;
import com.example.booksapi.dto.BookPatchRequest;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET all books
    @GetMapping(produces = {
            "application/json",
            "application/xml"
    })
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // GET book by ID
    @GetMapping(value = "/{id}", produces = {
            "application/json",
            "application/xml"
    })
    public ResponseEntity<BookResponse> getBookById(
            @PathVariable Long id) {

        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // POST create book
    @PostMapping(consumes = {
            "application/json",
            "application/xml"
    }, produces = {
            "application/json",
            "application/xml"
    })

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

    // PUT update book
    @PutMapping(value = "/{id}", consumes = {
            "application/json",
            "application/xml"
    }, produces = {
            "application/json",
            "application/xml"
    })

    public ResponseEntity<BookResponse> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {

        return ResponseEntity.ok(
                bookService.updateBook(id, request));
    }

    // PATCH partially update book
    @PatchMapping(value = "/{id}", consumes = "application/json",
            produces = {
                    "application/json",
                    "application/xml"
            })
    public ResponseEntity<BookResponse> patchBook(
            @PathVariable Long id,
            @RequestBody BookPatchRequest request) {

        return ResponseEntity.ok(
                bookService.patchBook(id, request));
    }

    // DELETE book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }

    // SEARCH books by category
    @GetMapping("/search")
    public ResponseEntity<List<BookResponse>> searchBooks(
            @RequestParam String category) {

        return ResponseEntity.ok(
                bookService.searchBooks(category));
    }

    // API Version 1
    @GetMapping(value = "/v1", produces = {
            "application/json",
            "application/xml"
    })
    public ResponseEntity<List<BookResponse>> getAllBooksV1() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }
}
