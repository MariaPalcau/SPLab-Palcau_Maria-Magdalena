package com.example.proj.commands;

public class DeleteElementCommand implements Command {
    private final CommandContext context;
    private final Long id;

    public DeleteElementCommand(CommandContext context, Long id) {
        this.context = context;
        this.id = id;
    }

    @Override
    public void execute() {
        context.getElementsService().deleteElement(id);
    }
}
