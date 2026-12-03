package com.example.book.commands;

import com.example.book.model.Author;
import com.example.book.model.Book;
import com.example.book.persistence.CrudRepository;
import org.springframework.stereotype.Component;

@Component
public class CommandContext {
    private final CrudRepository<Book, Long> booksRepository;
    private final CrudRepository<Author, Long> authorsRepository;

    public CommandContext(CrudRepository<Book, Long> booksRepository, CrudRepository<Author, Long> authorsRepository) {
        this.booksRepository = booksRepository;
        this.authorsRepository = authorsRepository;
    }

    public CrudRepository<Book, Long> getBooksRepository() {
        return booksRepository;
    }

    public CrudRepository<Author, Long> getAuthorsRepository() {
        return authorsRepository;
    }
}
