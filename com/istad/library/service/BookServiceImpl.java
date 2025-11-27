package com.istad.library.service;

import com.istad.library.model.Book;
import com.istad.library.repository.BookRepository;
import com.istad.library.repository.BookRepositoryImpl;
import java.util.List;
import java.util.UUID;

public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    public BookServiceImpl() {
        this.bookRepository = new BookRepositoryImpl();
    }

    @Override
    public List<Book> listBooks() {
        return bookRepository.findAll();
    }

    @Override
    public void createBook(Book book) {
        // Generate a random ID (8 characters long)
        String id = UUID.randomUUID().toString().substring(0, 8);
        book.setId(id);
        book.setStatus(true);
        bookRepository.save(book);
    }

    @Override
    public void removeBook(String id) {
        bookRepository.deleteById(id);
    }
}