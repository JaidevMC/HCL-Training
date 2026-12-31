
package com.example.booksapi.repository;

import com.example.booksapi.entity.Book;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthor_NameContainingIgnoreCase(String name);

    // Fetch books belonging to a particular author ID
    List<Book> findByAuthor_Id(Long authorId);

    @Query("SELECT b FROM Book b WHERE b.category = :category")
    List<Book> findBooksByCategory(
            @Param("category") String category);

    @Query(
            value = "SELECT b FROM Book b LEFT JOIN FETCH b.author",
            countQuery = "SELECT COUNT(b) FROM Book b"
    )
    Page<Book> findAllWithAuthor(Pageable pageable);
}
