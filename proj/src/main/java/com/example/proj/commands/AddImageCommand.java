package com.example.proj.commands;

import com.example.proj.model.Property;
import org.springframework.web.multipart.MultipartFile;

public class AddImageCommand implements Command {
    private final CommandContext context;
    private final Long propertyId;
    private final MultipartFile file;
    private Property result;

    public AddImageCommand(CommandContext context, Long propertyId, MultipartFile file) {
        this.context = context;
        this.propertyId = propertyId;
        this.file = file;
    }

    @Override
    public void execute() {
        result = context.getElementsService().addImage(propertyId, file);
    }

    public Property getResult() {
        return result;
    }
}
