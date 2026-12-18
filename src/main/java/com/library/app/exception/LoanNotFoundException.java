package com.library.app.exception;

public class LoanNotFoundException extends NotFoundException {
    public LoanNotFoundException(Long id) {
        super("Loan not found: " + id);
    }
}