package com.library.app.service;

import com.library.app.dto.CreateMemberRequest;
import com.library.app.dto.MemberDto;
import com.library.app.exception.MemberNotFoundException;
import com.library.app.model.Member;
import com.library.app.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<MemberDto> findAll() {
        return memberRepository.findAll().stream().map(MemberDto::from).toList();
    }

    public MemberDto findById(Long id) {
        return MemberDto.from(getMember(id));
    }

    @Transactional
    public MemberDto create(CreateMemberRequest request) {
        Member member = new Member(request.name(), request.email(), LocalDate.now());
        return MemberDto.from(memberRepository.save(member));
    }

    @Transactional
    public MemberDto update(Long id, CreateMemberRequest request) {
        Member member = getMember(id);
        member.setName(request.name());
        member.setEmail(request.email());
        return MemberDto.from(member);
    }

    @Transactional
    public void delete(Long id) {
        memberRepository.delete(getMember(id));
    }

    private Member getMember(Long id) {
        return memberRepository.findById(id).orElseThrow(() -> new MemberNotFoundException(id));
    }
}