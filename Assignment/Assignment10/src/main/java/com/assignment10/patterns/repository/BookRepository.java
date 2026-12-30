package com.assignment10.patterns.repository;

import java.util.List;

public interface BookRepository {

    void save(Book book);

    List<Book> findAll();
}