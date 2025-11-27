package com.istad.library.service;

import com.istad.library.model.Book;
import java.util.List;

public interface BookService {
    List<Book> listBooks();

    void createBook(Book book);

    void removeBook(String id);
}