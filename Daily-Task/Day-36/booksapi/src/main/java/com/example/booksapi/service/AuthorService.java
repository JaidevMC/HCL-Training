
package com.example.booksapi.service;

import com.example.booksapi.dto.AuthorRequest;
import com.example.booksapi.dto.AuthorResponse;
import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.entity.Author;
import com.example.booksapi.exception.ResourceNotFoundException;
import com.example.booksapi.repository.AuthorRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookService bookService;

    public AuthorService(
            AuthorRepository authorRepository,
            BookService bookService) {

        this.authorRepository = authorRepository;
        this.bookService = bookService;
    }

    private AuthorResponse convertToResponse(Author author) {
        return new AuthorResponse(
                author.getId(),
                author.getName()
        );
    }

    // Get all authors with pagination
    @Transactional(readOnly = true)
    public Page<AuthorResponse> getAllAuthors(Pageable pageable) {
        return authorRepository.findAll(pageable)
                .map(this::convertToResponse);
    }

    // Get author by ID
    @Transactional(readOnly = true)
    public AuthorResponse getAuthorById(Long id) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author", id));

        return convertToResponse(author);
    }

    // Create author
    public AuthorResponse createAuthor(AuthorRequest request) {

        if (authorRepository.existsByNameIgnoreCase(request.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An author with this name already exists"
            );
        }

        Author author = new Author(request.name());

        return convertToResponse(
                authorRepository.save(author)
        );
    }

    // Update author
    public AuthorResponse updateAuthor(
            Long id,
            AuthorRequest request) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author", id));

        if (authorRepository.existsByNameIgnoreCaseAndIdNot(
                request.name(), id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Another author with this name already exists"
            );
        }

        author.setName(request.name());

        return convertToResponse(
                authorRepository.save(author)
        );
    }

    // Delete author
    public void deleteAuthor(Long id) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author", id));

        if (!author.getBooks().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete an author who has associated books"
            );
        }

        authorRepository.delete(author);
    }

    // Get books by author ID (existing feature)
    @Transactional(readOnly = true)
    public List<BookResponse> getBooksByAuthorId(Long id) {

        if (!authorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Author", id);
        }

        return bookService.getBooksByAuthorId(id);
    }
}
