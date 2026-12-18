package com.library.app.service;

import com.library.app.dto.BookDto;
import com.library.app.dto.CreateBookRequest;
import com.library.app.exception.AuthorNotFoundException;
import com.library.app.exception.BookNotFoundException;
import com.library.app.exception.BusinessRuleException;
import com.library.app.model.Author;
import com.library.app.model.Book;
import com.library.app.repository.AuthorRepository;
import com.library.app.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public List<BookDto> findAll() {
        return bookRepository.findAll().stream().map(BookDto::from).toList();
    }

    public BookDto findById(Long id) {
        return BookDto.from(getBook(id));
    }

    @Transactional
    public BookDto create(CreateBookRequest request) {
        if (bookRepository.existsByIsbn(request.isbn())) {
            throw new BusinessRuleException("A book with this isbn already exists");
        }
        Author author = getAuthor(request.authorId());
        Book book = new Book(request.title(), request.isbn(),
                request.publishedYear(), request.copies(), author);
        return BookDto.from(bookRepository.save(book));
    }

    @Transactional
    public BookDto update(Long id, CreateBookRequest request) {
        Book book = getBook(id);
        if (bookRepository.existsByIsbnAndIdNot(request.isbn(), id)) {
            throw new BusinessRuleException("A book with this isbn already exists");
        }
        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        book.setPublishedYear(request.publishedYear());
        book.setCopies(request.copies());
        book.setAuthor(getAuthor(request.authorId()));
        return BookDto.from(book);
    }

    @Transactional
    public void delete(Long id) {
        bookRepository.delete(getBook(id));
    }

    private Book getBook(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
    }

    private Author getAuthor(Long id) {
        return authorRepository.findById(id).orElseThrow(() -> new AuthorNotFoundException(id));
    }

    public List<BookDto> findByAuthor(Long authorId) {
    getAuthor(authorId);
    return bookRepository.findByAuthorId(authorId).stream().map(BookDto::from).toList();
}
}