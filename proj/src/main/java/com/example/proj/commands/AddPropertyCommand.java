package com.example.proj.commands;

import com.example.proj.model.Property;

public class AddPropertyCommand implements Command{
    private final CommandContext context;
    private final Property property;
    private Property createdProperty;

    public AddPropertyCommand(CommandContext context, Property property) {
        this.context = context;
        this.property = property;
    }

    @Override
    public void execute() {
        createdProperty = context.getPropertiesService().createProperty(property);
    }

    public Property getCreatedProperty() {
        return createdProperty;
    }
}
