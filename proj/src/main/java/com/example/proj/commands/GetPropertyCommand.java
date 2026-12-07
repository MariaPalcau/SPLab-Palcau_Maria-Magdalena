package com.example.proj.commands;
import com.example.proj.model.Property;

import java.util.Optional;

public class GetPropertyCommand implements Command {
    private final CommandContext c;
    private Property property;
    private final Long id;

    public GetPropertyCommand(CommandContext c, Long id){
        this.c = c;
        this.id = id;
    }
    @Override
    public void execute(){
        property = c.getPropertiesService().getProperty(id);
    }

    public Property getProperty(){
        return property;
    }
}
