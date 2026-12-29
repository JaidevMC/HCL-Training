
package com.example.booksapi.service;

import com.example.booksapi.dto.BookRequest;
import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.dto.BookPatchRequest;
import com.example.booksapi.dto.BorrowRequest;
import com.example.booksapi.dto.VersionUpdateRequest;

import com.example.booksapi.entity.Author;
import com.example.booksapi.entity.Book;

import com.example.booksapi.exception.ResourceNotFoundException;
import com.example.booksapi.repository.AuthorRepository;
import com.example.booksapi.repository.BookRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(
            BookRepository bookRepository,
            AuthorRepository authorRepository) {

        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    private Author getOrCreateAuthor(String authorName) {
        return authorRepository.findByNameIgnoreCase(authorName)
                .orElseGet(() ->
                        authorRepository.save(new Author(authorName)));
    }

    private BookResponse convertToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor() != null
                        ? book.getAuthor().getName()
                        : null,
                book.getCategory(),
                book.getQuantity(),
                book.getIsbn()
        );
    }

    @Transactional(readOnly = true)
    public List<BookResponse> getAllBooks() {
        return bookRepository.findAllWithAuthor(Pageable.unpaged())
                .getContent()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get books belonging to a particular author
    @Transactional(readOnly = true)
    public List<BookResponse> getBooksByAuthorId(Long authorId) {
        return bookRepository.findByAuthor_Id(authorId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Page<BookResponse> getBooks(Pageable pageable) {
        return bookRepository.findAllWithAuthor(pageable)
                .map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        return convertToResponse(book);
    }

    public BookResponse createBook(BookRequest request) {
        Author author = getOrCreateAuthor(request.author());

        Book book = new Book(
                request.title(),
                author,
                request.category(),
                request.quantity(),
                request.isbn()
        );

        return convertToResponse(bookRepository.save(book));
    }

    public BookResponse updateBook(Long id, BookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        Author author = getOrCreateAuthor(request.author());

        book.setTitle(request.title());
        book.setAuthor(author);
        book.setCategory(request.category());
        book.setQuantity(request.quantity());
        book.setIsbn(request.isbn());

        return convertToResponse(bookRepository.save(book));
    }

    public BookResponse patchBook(
            Long id, BookPatchRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        if (request.title() != null) {
            book.setTitle(request.title());
        }

        if (request.author() != null) {
            book.setAuthor(getOrCreateAuthor(request.author()));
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

        return convertToResponse(bookRepository.save(book));
    }

    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        bookRepository.delete(book);
    }

    @Transactional(readOnly = true)
    public List<BookResponse> searchBooks(String category) {
        return bookRepository.findBooksByCategory(category)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Transactional borrow operation
    @Transactional
    public BookResponse borrowBook(
            Long id,
            BorrowRequest request,
            boolean simulateFailure) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        if (book.getQuantity() < request.quantity()) {
            throw new IllegalStateException(
                    "Not enough copies available");
        }

        book.setQuantity(
                book.getQuantity() - request.quantity());

        bookRepository.saveAndFlush(book);

        if (simulateFailure) {
            throw new IllegalStateException(
                    "Simulated failure. Transaction must roll back.");
        }

        return convertToResponse(book);
    }

    @Transactional
    public BookResponse updateBookWithVersion(
            Long id,
            VersionUpdateRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book", id));

        if (!book.getVersion().equals(request.version())) {
            throw new ObjectOptimisticLockingFailureException(
                    Book.class, id);
        }

        book.setTitle(request.title());

        Book updatedBook = bookRepository.saveAndFlush(book);

        return convertToResponse(updatedBook);
    }
}
