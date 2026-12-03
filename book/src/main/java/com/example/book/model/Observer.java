package com.example.book.model;

import java.io.IOException;

public interface Observer {
    void update(Book b) throws IOException;
}
