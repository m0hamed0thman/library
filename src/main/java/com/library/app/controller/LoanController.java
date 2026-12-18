package com.library.app.controller;

import com.library.app.dto.CreateLoanRequest;
import com.library.app.dto.LoanDto;
import com.library.app.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public List<LoanDto> findAll() {
        return loanService.findAll();
    }

    @GetMapping("/{id}")
    public LoanDto findById(@PathVariable Long id) {
        return loanService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanDto create(@Valid @RequestBody CreateLoanRequest request) {
        return loanService.create(request);
    }

    @PutMapping("/{id}/return")
    public LoanDto returnLoan(@PathVariable Long id) {
        return loanService.returnLoan(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        loanService.delete(id);
    }
}