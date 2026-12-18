package com.alsati.bookmanagementapi.service;

import com.alsati.bookmanagementapi.model.Book;

import java.util.List;

public interface BookService {

    List<Book> getAllBooks();

    Book createBook(Book book);

    void deleteBook(Long id);
}
