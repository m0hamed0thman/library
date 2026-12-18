package com.library.app.dto;

import com.library.app.model.Loan;
import java.time.LocalDate;

public record LoanDto(Long id, Long bookId, String bookTitle, Long memberId,
                      String memberName, LocalDate borrowedOn, LocalDate dueOn,
                      boolean returned) {

    public static LoanDto from(Loan loan) {
        return new LoanDto(loan.getId(),
                loan.getBook().getId(), loan.getBook().getTitle(),
                loan.getMember().getId(), loan.getMember().getName(),
                loan.getBorrowedOn(), loan.getDueOn(), loan.isReturned());
    }
}