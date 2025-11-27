package com.istad.library.controller;

import com.istad.library.model.Book;
import com.istad.library.service.BookService;
import com.istad.library.service.BookServiceImpl;
import com.istad.library.util.InputUtil;
import com.istad.library.util.ViewUtil;

public class BookController {

    private final BookService bookService;

    public BookController() {
        this.bookService = new BookServiceImpl();
    }

    public void index() {
        do {
            ViewUtil.printMenu();

            Integer option = InputUtil.getInteger("Choose Option");

            switch (option) {
                case 1 -> {
                    ViewUtil.printHeader("Book List");
                    ViewUtil.printBookList(bookService.listBooks());
                }
                case 2 -> {
                    ViewUtil.printHeader("Add Book");
                    String title = InputUtil.getText("Enter Title");
                    String author = InputUtil.getText("Enter Author");
                    String isbn = InputUtil.getText("Enter ISBN");
                    Integer year = InputUtil.getInteger("Enter Published Year");

                    Book newBook = new Book(title, author, isbn, year);
                    bookService.createBook(newBook);
                    System.out.println(">> Book added successfully!");
                }
                case 3 -> {
                    ViewUtil.printHeader("Delete Book");
                    String id = InputUtil.getText("Enter Book ID to Delete");
                    bookService.removeBook(id);
                    System.out.println(">> Book deleted (if it existed).");
                }
                case 0 -> {
                    System.out.println("Exiting Book Menu...");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        } while (true);
    }
}