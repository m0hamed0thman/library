package com.library.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


public class AuthorNotFoundException extends NotFoundException {
    public AuthorNotFoundException(Long id) {
        super("I've never seen that mug before : " + id);
    }
}