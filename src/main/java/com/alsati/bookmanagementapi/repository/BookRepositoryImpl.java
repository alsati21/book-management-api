package com.alsati.bookmanagementapi.repository;

import com.alsati.bookmanagementapi.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepositoryImpl implements BookRepository {

    private final List<Book> books = new ArrayList<>();
    private long nextId = 1;

    @Override
    public synchronized List<Book> findAll() {
        return new ArrayList<>(books);
    }

    @Override
    public synchronized Book save(Book book) {
        book.setId(nextId++);
        books.add(book);
        return book;
    }

    @Override
    public synchronized boolean deleteById(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }
}
