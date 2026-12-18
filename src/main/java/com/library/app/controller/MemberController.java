package com.library.app.controller;

import com.library.app.dto.CreateMemberRequest;
import com.library.app.dto.LoanDto;
import com.library.app.dto.MemberDto;
import com.library.app.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.library.app.service.LoanService;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;
    private final LoanService loanService;

    public MemberController(MemberService memberService,LoanService loanService) {
        this.memberService = memberService;
        this.loanService =loanService;
    }

    @GetMapping
    public List<MemberDto> findAll() {
        return memberService.findAll();
    }

    @GetMapping("/{id}")
    public MemberDto findById(@PathVariable Long id) {
        return memberService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberDto create(@Valid @RequestBody CreateMemberRequest request) {
        return memberService.create(request);
    }

    @PutMapping("/{id}")
    public MemberDto update(@PathVariable Long id, @Valid @RequestBody CreateMemberRequest request) {
        return memberService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        memberService.delete(id);
    }

    @GetMapping("/{id}/loans")
    public List<LoanDto> findLoans(@PathVariable Long id) {
       return loanService.findByMember(id);
    }
}