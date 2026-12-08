package com.example.proj.commands;

import com.example.proj.model.BaseElement;

public class GetElementCommand implements Command {
    private final CommandContext context;
    private final Long id;
    private BaseElement element;

    public GetElementCommand(CommandContext context, Long id) {
        this.context = context;
        this.id = id;
    }

    @Override
    public void execute() {
        this.element = context.getElementsService().getElement(id);
    }

    public BaseElement getElement() {
        return element;
    }
}
