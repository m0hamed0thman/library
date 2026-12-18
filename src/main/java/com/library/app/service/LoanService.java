package com.library.app.service;

import com.library.app.dto.CreateLoanRequest;
import com.library.app.dto.LoanDto;
import com.library.app.exception.*;
import com.library.app.model.Book;
import com.library.app.model.Loan;
import com.library.app.model.Member;
import com.library.app.repository.BookRepository;
import com.library.app.repository.LoanRepository;
import com.library.app.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public LoanService(LoanRepository loanRepository, BookRepository bookRepository,
                       MemberRepository memberRepository) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    public List<LoanDto> findAll() {
        return loanRepository.findAll().stream().map(LoanDto::from).toList();
    }

    public LoanDto findById(Long id) {
        return LoanDto.from(getLoan(id));
    }

    @Transactional
    public LoanDto create(CreateLoanRequest request) {
        Book book = bookRepository.findById(request.bookId())
                .orElseThrow(() -> new BookNotFoundException(request.bookId()));
        Member member = memberRepository.findById(request.memberId())
                .orElseThrow(() -> new MemberNotFoundException(request.memberId()));

        // Rule 2: a free copy must be left
        long activeLoans = loanRepository.countByBookIdAndReturnedFalse(book.getId());
        if (activeLoans >= book.getCopies()) {
            throw new BusinessRuleException("No copies of this book are available");
        }

        // Rule 3: the member can't borrow the same book twice at once
        if (loanRepository.existsByBookIdAndMemberIdAndReturnedFalse(book.getId(), member.getId())) {
            throw new BusinessRuleException("This member already has this book and hasn't returned it");
        }

        LocalDate today = LocalDate.now();
        Loan loan = new Loan(book, member, today, today.plusDays(14));
        return LoanDto.from(loanRepository.save(loan));
    }

    @Transactional
    public LoanDto returnLoan(Long id) {
        Loan loan = getLoan(id);

        // Rule 4: a loan can be returned only once
        if (loan.isReturned()) {
            throw new BusinessRuleException("This loan was already returned");
        }
        loan.setReturned(true);
        return LoanDto.from(loan);
    }

    @Transactional
    public void delete(Long id) {
        loanRepository.delete(getLoan(id));
    }

    private Loan getLoan(Long id) {
        return loanRepository.findById(id).orElseThrow(() -> new LoanNotFoundException(id));
    }

    public List<LoanDto> findByMember(Long memberId) {
    if (!memberRepository.existsById(memberId)) {
        throw new MemberNotFoundException(memberId);
    }
    return loanRepository.findByMemberId(memberId).stream().map(LoanDto::from).toList();
}
}