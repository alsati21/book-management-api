package com.alsati.bookmanagementapi.repository;

import com.alsati.bookmanagementapi.model.Book;

import java.util.List;

public interface BookRepository {

    List<Book> findAll();

    Book save(Book book);

    boolean deleteById(Long id);
}
