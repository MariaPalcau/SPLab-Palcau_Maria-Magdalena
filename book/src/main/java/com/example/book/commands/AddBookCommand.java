package com.example.book.commands;

import com.example.book.model.Book;
import com.example.book.persistence.BooksRepository;
import com.example.book.services.BooksService;

public class AddBookCommand implements Command{
    private final CommandContext context;
    private final Book book;
    private Book createdBook;

    public AddBookCommand(CommandContext context, Book book) {
        this.context = context;
        this.book = book;
    }

    @Override
    public void execute() {
        createdBook = context.getBooksRepository().save(book);
    }

    public Book getCreatedBook() {
        return createdBook;
    }
}
