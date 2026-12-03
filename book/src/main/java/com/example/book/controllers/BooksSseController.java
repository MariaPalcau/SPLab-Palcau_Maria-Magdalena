package com.example.book.controllers;

import com.example.book.model.Observer;
import com.example.book.model.SseObserver;
import com.example.book.model.allBooksSubject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyEmitter;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class BooksSseController {
    private final allBooksSubject abs;

    public BooksSseController(allBooksSubject abs) {
        this.abs = abs;
    }

    @GetMapping("/books-sse")
    public ResponseBodyEmitter getBooksSse() {
        final SseEmitter emitter = new SseEmitter(0L);
        Observer observer = new SseObserver(emitter);
        abs.registerObserver(observer);
        return emitter;
    }
}
