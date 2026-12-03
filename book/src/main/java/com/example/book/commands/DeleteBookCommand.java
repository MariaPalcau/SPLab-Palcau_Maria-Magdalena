package com.example.book.commands;

import com.example.book.model.Book;
import com.example.book.services.BooksService;

import java.util.Optional;

public class DeleteBookCommand implements Command {
    private final CommandContext c;
    private final Long id;
    private boolean deleted;

    public DeleteBookCommand(CommandContext c, Long id){
        this.c = c;
        this.id = id;
    }
    @Override
    public void execute(){
        Optional<Book> result = c.getBooksRepository().findById(id);
        if (result.isPresent()) {
            c.getBooksRepository().deleteById(id);
            deleted = true;
        }
    }

    public boolean isDeleted(){
        return deleted;
    }
}
