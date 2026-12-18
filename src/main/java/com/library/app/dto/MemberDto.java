package com.library.app.dto;

import com.library.app.model.Member;
import java.time.LocalDate;

public record MemberDto(Long id, String name, String email, LocalDate joinedOn) {

    public static MemberDto from(Member member) {
        return new MemberDto(member.getId(), member.getName(),
                member.getEmail(), member.getJoinedOn());
    }
}