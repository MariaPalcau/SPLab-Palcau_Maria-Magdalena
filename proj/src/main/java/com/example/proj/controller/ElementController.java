package com.example.proj.controller;
import com.example.proj.commands.*;
import com.example.proj.model.BaseElement;
import com.example.proj.model.Property;
import com.example.proj.model.Statistics;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/elements")
public class ElementController {
    private final CommandContext context;
    private final Invoker inv;

    public ElementController(CommandContext context, Invoker inv) {
        this.context = context;
        this.inv = inv;
    }

    @GetMapping
    public ResponseEntity<List<BaseElement>> showElements() {
        GetElementsCommand command = new GetElementsCommand(context);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.ok(command.getElements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseElement> showElement(@PathVariable Long id) {
        GetElementCommand command = new GetElementCommand(context, id);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.ok(command.getElement());
    }

    @PostMapping
    public ResponseEntity<BaseElement> addRootElement(@RequestBody BaseElement element) {
        AddElementCommand command = new AddElementCommand(context, element);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.status(201).body(command.getCreatedElement());
    }

    @PostMapping("/{id}/children")
    public ResponseEntity<BaseElement> addChildElement(@PathVariable Long id, @RequestBody BaseElement child) {
        AddChildElementCommand command = new AddChildElementCommand(context, id, child);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.status(201).body(command.getUpdatedParent());
    }

    @PostMapping(path = "/{id}/images", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Property> addImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        AddImageCommand command = new AddImageCommand(context, id, file);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.status(201).body(command.getResult());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseElement> updateElement(@PathVariable Long id, @RequestBody BaseElement element) {
        UpdateElementCommand command = new UpdateElementCommand(context, id, element);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.ok(command.getUpdatedElement());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteElement(@PathVariable Long id) {
        DeleteElementCommand command = new DeleteElementCommand(context, id);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats")
    public ResponseEntity<Statistics> globalStats()  {
        GetStatisticsCommand command = new GetStatisticsCommand(context);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.ok(command.getStatistics());
    }

    @GetMapping("/{id}/stats")
    public ResponseEntity<Statistics> elementStats(@PathVariable Long id) {
        GetStatisticsCommand command = new GetStatisticsCommand(context, id);
        inv.setCommand(command);
        inv.execute();
        return ResponseEntity.ok(command.getStatistics());
    }
}
