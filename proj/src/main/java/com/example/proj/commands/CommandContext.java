package com.example.proj.commands;

import com.example.proj.service.ElementsService;
import org.springframework.stereotype.Component;

@Component
public class CommandContext {
    private final ElementsService elementsService;

    public CommandContext(ElementsService elementsService) {
        this.elementsService = elementsService;
    }
    public ElementsService getElementsService() {
        return elementsService;
    }

}
