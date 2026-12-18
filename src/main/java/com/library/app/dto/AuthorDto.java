package com.library.app.dto;

import com.library.app.model.Author;

public record AuthorDto(Long id, String name, String country) {

    public static AuthorDto from(Author author) {
        return new AuthorDto(author.getId(), author.getName(), author.getCountry());
    }
}