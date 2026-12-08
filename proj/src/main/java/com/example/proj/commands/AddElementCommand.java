package com.example.proj.commands;

import com.example.proj.model.BaseElement;

public class AddElementCommand implements Command {
    private final CommandContext context;
    private final BaseElement element;
    private BaseElement createdElement;

    public AddElementCommand(CommandContext context, BaseElement element) {
        this.context = context;
        this.element = element;
    }

    @Override
    public void execute() {
        this.createdElement = context.getElementsService().createElement(element);
    }

    public BaseElement getCreatedElement() {
        return createdElement;
    }
}
