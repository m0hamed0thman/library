package com.library.app.exception;

public class BookNotFoundException extends NotFoundException {
    public BookNotFoundException(Long id) {
        super("This Book not Found Write ISBN Correct ya el tetchak fe edek : " + id);
    }
}