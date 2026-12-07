package com.example.proj.commands;
import com.example.proj.model.Property;

import java.util.Optional;

public class UpdatePropertyCommand implements Command {
    private final CommandContext context;
    private final Long id;
    private final Property newData;
    private Property result;

    public UpdatePropertyCommand(CommandContext context, Long id, Property newData) {
        this.context = context;
        this.id = id;
        this.newData = newData;
    }

    @Override
    public void execute() {
        result = context.getPropertiesService().updateProperty(id, newData);
    }

    public Property getUpdatedProperty() {
        return result;
    }
}
