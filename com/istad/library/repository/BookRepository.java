package com.istad.library.repository;

import com.istad.library.model.Book;
import java.util.List;

public interface BookRepository {
    List<Book> findAll();

    void save(Book book);

    void deleteById(String id);
}