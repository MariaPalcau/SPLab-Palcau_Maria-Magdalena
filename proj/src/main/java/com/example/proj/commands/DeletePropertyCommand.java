package com.example.proj.commands;
import com.example.proj.model.Property;

import java.util.Optional;

public class DeletePropertyCommand implements Command {
    private final CommandContext c;
    private final Long id;
    private boolean deleted;

    public DeletePropertyCommand(CommandContext c, Long id){
        this.c = c;
        this.id = id;
    }
    @Override
    public void execute(){
        c.getPropertiesService().deleteProperty(id);
        deleted = true;
    }

    public boolean isDeleted(){
        return deleted;
    }
}
