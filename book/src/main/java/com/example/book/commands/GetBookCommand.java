package com.example.book.commands;

import com.example.book.model.Book;

import java.util.Optional;

public class GetBookCommand implements Command {
    private final CommandContext c;
    private Optional<Book> book;
    private final Long id;

    public GetBookCommand(CommandContext c, Long id){
        this.c = c;
        this.id = id;
    }
    @Override
    public void execute(){
        book = c.getBooksRepository().findById(id);
    }

    public Optional<Book> getBook(){
        return book;
    }
}
