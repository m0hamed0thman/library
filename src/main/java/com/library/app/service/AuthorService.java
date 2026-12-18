package com.library.app.service;

import com.library.app.dto.AuthorDto;
import com.library.app.dto.CreateAuthorRequest;
import com.library.app.exception.AuthorNotFoundException;
import com.library.app.model.Author;
import com.library.app.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<AuthorDto> findAll() {
        return authorRepository.findAll().stream().map(AuthorDto::from).toList();
    }

    public AuthorDto findById(Long id) {
        return AuthorDto.from(getAuthor(id));
    }

    @Transactional
    public AuthorDto create(CreateAuthorRequest request) {
        Author author = new Author(request.name(), request.country());
        return AuthorDto.from(authorRepository.save(author));
    }

    @Transactional
    public AuthorDto update(Long id, CreateAuthorRequest request) {
        Author author = getAuthor(id);
        author.setName(request.name());
        author.setCountry(request.country());
        return AuthorDto.from(author);
    }

    @Transactional
    public void delete(Long id) {
        authorRepository.delete(getAuthor(id));
    }

    private Author getAuthor(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException(id));
    }
}