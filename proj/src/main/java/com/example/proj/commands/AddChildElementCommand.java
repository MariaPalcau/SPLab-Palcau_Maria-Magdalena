package com.example.proj.commands;

import com.example.proj.model.BaseElement;

public class AddChildElementCommand implements Command {
    private final CommandContext context;
    private final Long parentId;
    private final BaseElement child;
    private BaseElement updatedParent;

    public AddChildElementCommand(CommandContext context, Long parentId, BaseElement child) {
        this.context = context;
        this.parentId = parentId;
        this.child = child;
    }

    @Override
    public void execute() {
        this.updatedParent = context.getElementsService().addElement(parentId, child);
    }

    public BaseElement getUpdatedParent() {
        return updatedParent;
    }
}
