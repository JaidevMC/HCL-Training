
package com.library.backend.controller;

import com.library.backend.Book;
import com.library.backend.repository.BookRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import com.library.backend.repository.BorrowingRepository;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository bookRepository;
    private final BorrowingRepository borrowingRepository;;

    public BookController(BookRepository bookRepository, BorrowingRepository borrowingRepository) {

        this.bookRepository = bookRepository;
        this.borrowingRepository = borrowingRepository;
    }

    // Get all books
    @GetMapping
    public List<Book> getAllBooks() {

        List<Book> books = bookRepository.findAll();

        for (Book book : books) {
            long borrowedCount =
                    borrowingRepository.countByBook_IdAndStatus(
                            book.getId(), "BORROWED");

            int availableCopies =
                    book.getQuantity() - (int) borrowedCount;

            book.setAvailableCopies(availableCopies);
        }

        return books;
    }

    // Add a new book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookRepository.deleteById(id);
    }
    // Update an existing book
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book updatedBook) {

        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setCategory(updatedBook.getCategory());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setQuantity(updatedBook.getQuantity());

        return bookRepository.save(existingBook);
    }
}
