package com.example.proj.commands;
import com.example.proj.persistence.CrudRepository;
import com.example.proj.model.Property;
import com.example.proj.service.PropertiesService;
import org.springframework.stereotype.Component;

@Component
public class CommandContext {
    private final PropertiesService propertiesService;

    public CommandContext(PropertiesService propertiesService) {
        this.propertiesService = propertiesService;
    }
    public PropertiesService getPropertiesService() {
        return propertiesService;
    }}
