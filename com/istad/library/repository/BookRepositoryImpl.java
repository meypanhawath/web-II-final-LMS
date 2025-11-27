package com.istad.library.repository;

import com.istad.library.model.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookRepositoryImpl implements BookRepository {
    private final List<Book> bookList = new ArrayList<>();

    public BookRepositoryImpl() {

        Book b1 = new Book("Clean Code", "Robert Martin", "978-01323", 2008);
        b1.setId(UUID.randomUUID().toString().substring(0, 8));
        bookList.add(b1);

        Book b2 = new Book("Java Programming", "James Gosling", "978-09999", 2020);
        b2.setId(UUID.randomUUID().toString().substring(0, 8));
        bookList.add(b2);
    }

    @Override
    public List<Book> findAll() {
        return bookList;
    }

    @Override
    public void save(Book book) {
        bookList.add(book);
    }

    @Override
    public void deleteById(String id) {
        bookList.removeIf(b -> b.getId() != null && b.getId().equals(id));
    }
}