
package com.example.booksapi.service;

import com.example.booksapi.dto.BookRequest;
import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.dto.BookPatchRequest;
import com.example.booksapi.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<BookResponse> books = new ArrayList<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    // Get all books
    public List<BookResponse> getAllBooks() {
        return books;
    }

    // Get book by ID
    public BookResponse getBookById(Long id) {
        return books.stream()
                .filter(book -> book.id().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));
    }

    // Create book
    public BookResponse createBook(BookRequest request) {

        BookResponse book = new BookResponse(
                idGenerator.getAndIncrement(),
                request.title(),
                request.author(),
                request.category(),
                request.quantity(),
                request.isbn()
        );

        books.add(book);

        return book;
    }

    // Update book
    public BookResponse updateBook(Long id, BookRequest request) {

        BookResponse oldBook = getBookById(id);

        BookResponse updatedBook = new BookResponse(
                id,
                request.title(),
                request.author(),
                request.category(),
                request.quantity(),
                request.isbn()
        );

        books.set(books.indexOf(oldBook), updatedBook);

        return updatedBook;
    }
    // PATCH partially update book
    public BookResponse patchBook(Long id, BookPatchRequest request) {

        BookResponse oldBook = getBookById(id);

        BookResponse updatedBook = new BookResponse(
                id,
                request.title() != null ? request.title() : oldBook.title(),
                request.author() != null ? request.author() : oldBook.author(),
                request.category() != null ? request.category() : oldBook.category(),
                request.quantity() != null ? request.quantity() : oldBook.quantity(),
                request.isbn() != null ? request.isbn() : oldBook.isbn()
        );

        books.set(books.indexOf(oldBook), updatedBook);

        return updatedBook;
    }


    // Delete book
    public void deleteBook(Long id) {
        BookResponse book = getBookById(id);
        books.remove(book);
    }

    // Search books by category
    public List<BookResponse> searchBooks(String category) {

        return books.stream()
                .filter(book ->
                        book.category().equalsIgnoreCase(category))
                .toList();
    }
}
