package com.example.booksapi.service;

import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.exception.ResourceNotFoundException;
import com.example.booksapi.model.Author;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final BookService bookService;

    public AuthorService(BookService bookService) {
        this.bookService = bookService;
    }

    // Get all authors from existing books
    public List<Author> getAllAuthors() {

        List<String> authorNames = bookService.getAllBooks()
                .stream()
                .map(BookResponse::author)
                .distinct()
                .toList();

        return java.util.stream.IntStream.range(0, authorNames.size())
                .mapToObj(i -> new Author((long) i + 1, authorNames.get(i)))
                .toList();
    }

    // Get books by author ID
    public List<BookResponse> getBooksByAuthorId(Long id) {

        Author author = getAllAuthors().stream()
                .filter(a -> a.id().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author", id));

        return bookService.getAllBooks().stream()
                .filter(book -> book.author().equalsIgnoreCase(author.name()))
                .toList();
    }
}