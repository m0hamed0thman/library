package com.library.app.dto;

import com.library.app.model.Book;

public record BookDto(Long id, String title, String isbn, int publishedYear,
                      int copies, Long authorId, String authorName) {

    public static BookDto from(Book book) {
        return new BookDto(book.getId(), book.getTitle(), book.getIsbn(),
                book.getPublishedYear(), book.getCopies(),
                book.getAuthor().getId(), book.getAuthor().getName());
    }
}