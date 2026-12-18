package com.library.app.exception;

public class MemberNotFoundException extends NotFoundException {
    public MemberNotFoundException(Long id) {
        super("Member not found: " + id);
    }
    
}
