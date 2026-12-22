
package com.example.booksapi.service;

import com.example.booksapi.dto.BookRequest;
import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.dto.BookPatchRequest;
import com.example.booksapi.entity.Book;
import com.example.booksapi.exception.ResourceNotFoundException;
import com.example.booksapi.repository.BookRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Convert Entity to Response DTO
    private BookResponse convertToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getQuantity(),
                book.getIsbn()
        );
    }

    // Get all books
    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get book by ID
    public BookResponse getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        return convertToResponse(book);
    }

    // Create book
    public BookResponse createBook(BookRequest request) {

        Book book = new Book(
                request.title(),
                request.author(),
                request.category(),
                request.quantity(),
                request.isbn()
        );

        Book savedBook = bookRepository.save(book);

        return convertToResponse(savedBook);
    }

    // Update book
    public BookResponse updateBook(Long id, BookRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setCategory(request.category());
        book.setQuantity(request.quantity());
        book.setIsbn(request.isbn());

        Book updatedBook = bookRepository.save(book);

        return convertToResponse(updatedBook);
    }

    // PATCH partially update book
    public BookResponse patchBook(
            Long id, BookPatchRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        if (request.title() != null) {
            book.setTitle(request.title());
        }

        if (request.author() != null) {
            book.setAuthor(request.author());
        }

        if (request.category() != null) {
            book.setCategory(request.category());
        }

        if (request.quantity() != null) {
            book.setQuantity(request.quantity());
        }

        if (request.isbn() != null) {
            book.setIsbn(request.isbn());
        }

        Book updatedBook = bookRepository.save(book);

        return convertToResponse(updatedBook);
    }

    // Delete book
    public void deleteBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        bookRepository.delete(book);
    }

    // Search books by category
    public List<BookResponse> searchBooks(String category) {

        return bookRepository.findBooksByCategory(category)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
}
