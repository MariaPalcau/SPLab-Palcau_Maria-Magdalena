package com.example.proj.controllers;

import com.example.proj.commands.*;
import com.example.proj.model.Property;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/properties")
public class PropertyController {
    private final CommandContext context;
    private final Invoker inv;

    public PropertyController(CommandContext context, Invoker i){
        this.context = context;
        this.inv = i;
    }

    @GetMapping
    public ResponseEntity<List<Property>> showProperties(){
        GetPropertiesCommand command = new GetPropertiesCommand(context);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.ok(command.getProperties());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Property> showProperty(@PathVariable Long id) {
        GetPropertyCommand command = new GetPropertyCommand(context, id);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.ok(command.getProperty());
    }
    @PostMapping
    public ResponseEntity<Property> addProperty(@RequestBody Property p) {
        AddPropertyCommand command = new AddPropertyCommand(context, p);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.status(201).body(command.getCreatedProperty());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Property> updateProperty(@PathVariable Long id, @RequestBody Property p) {
        UpdatePropertyCommand command = new UpdatePropertyCommand(context, id, p);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.ok(command.getUpdatedProperty());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        DeletePropertyCommand command = new DeletePropertyCommand(context, id);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.noContent().build();
    }
}
