package com.example.proj.commands;

import com.example.proj.model.BaseElement;

public class UpdateElementCommand implements Command {
    private final CommandContext context;
    private final Long id;
    private final BaseElement element;
    private BaseElement updatedElement;

    public UpdateElementCommand(CommandContext context, Long id, BaseElement element) {
        this.context = context;
        this.id = id;
        this.element = element;
    }

    @Override
    public void execute()  {
        this.updatedElement = context.getElementsService().updateElement(id, element);
    }

    public BaseElement getUpdatedElement() {
        return updatedElement;
    }
}
