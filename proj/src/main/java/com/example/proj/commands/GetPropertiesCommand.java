package com.example.proj.commands;
import com.example.proj.model.Property;

import java.util.List;

public class GetPropertiesCommand implements Command {

    private final CommandContext context;
    private List<Property> properties;

    public GetPropertiesCommand(CommandContext context) {
        this.context = context;
    }

    @Override
    public void execute() {
        properties = context.getPropertiesService().getAllProperties();
    }

    public List<Property> getProperties() {
        return properties;
    }
}
