package com.istad.library;

import com.istad.library.controller.BookController;

public class Main {
    public static void main(String[] args) {

        BookController bookController = new BookController();
        bookController.index();
    }
}
