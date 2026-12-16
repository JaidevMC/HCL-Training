
package com.example.restdesign.controller;

import com.example.restdesign.model.Book;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private List<Book> books = new ArrayList<>(
        List.of(
            new Book(1L, "Clean Code", "Robert Martin", 4),
            new Book(2L, "Java Programming", "James Gosling", 5)
        )
    );

    // GET - Retrieve all books
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(books);
    }

    // GET - Retrieve book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {

        Book book = findBookById(id);

        return ResponseEntity.ok(book);
    }

    // POST - Add a new book
    @PostMapping
    public ResponseEntity<Book> addBook(@Valid @RequestBody Book book) {

        books.add(book);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(book);
    }

    // PUT - Replace existing book details
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestBody Book updatedBook) {

        Book existingBook = findBookById(id);

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setQuantity(updatedBook.getQuantity());

        return ResponseEntity.ok(existingBook);
    }

    // PATCH - Update only book quantity
    @PatchMapping("/{id}/quantity")
    public ResponseEntity<Book> updateQuantity(
            @PathVariable Long id,
            @RequestBody int quantity) {

        Book existingBook = findBookById(id);

        existingBook.setQuantity(quantity);

        return ResponseEntity.ok(existingBook);
    }

    // DELETE - Delete a book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        Book existingBook = findBookById(id);

        books.remove(existingBook);

        return ResponseEntity.noContent().build();
    }

    // Find book by ID (reusable method)
    private Book findBookById(Long id) {

    return books.stream()
            .filter(book -> book.getId().equals(id))
            .findFirst()
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Book not found with ID: " + id
                )
            );
}
}
