package com.assignment10.patterns.repository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryBookRepository implements BookRepository {

    private final List<Book> books = new ArrayList<>();

    @Override
    public void save(Book book) {
        books.add(book);
        System.out.println("Book saved: " + book.getTitle());
    }

    @Override
    public List<Book> findAll() {
        return books;
    }
}