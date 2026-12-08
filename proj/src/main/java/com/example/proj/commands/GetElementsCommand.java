package com.example.proj.commands;

import com.example.proj.model.BaseElement;

import java.util.List;

public class GetElementsCommand implements Command {
    private final CommandContext context;
    private List<BaseElement> elements;

    public GetElementsCommand(CommandContext context) {
        this.context = context;
    }

    @Override
    public void execute() {
        this.elements = context.getElementsService().getAllElements();
    }

    public List<BaseElement> getElements() {
        return elements;
    }
}
