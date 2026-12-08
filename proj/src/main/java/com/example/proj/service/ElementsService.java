package com.example.proj.service;

import com.example.proj.model.*;
import com.example.proj.persistence.CrudRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;

import static java.util.stream.Stream.empty;

@Service
public class ElementsService {
    private final CrudRepository<BaseElement, Long> repo;
    private ImageStorageService imageStorage;

    public ElementsService(CrudRepository<BaseElement, Long> repo, ImageStorageService imageStorage) {
        this.repo = repo;
        this.imageStorage = imageStorage;
    }

    public List<BaseElement> getAllElements() {
        List<BaseElement> all = repo.findAll();
        List<Long> childIds = all.stream()
                .flatMap(e -> {
                    if (e instanceof Zone z) return z.getElements().stream();
                    if (e instanceof Property p) return p.getItems().stream();
                    return empty();
                }).map(BaseElement::getId).toList();
        return all.stream().filter(e -> !childIds.contains(e.getId())).toList();
    }

    public BaseElement getElement(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Element not found"));
    }

    public BaseElement createElement(BaseElement p) { return repo.save(p); }

    public BaseElement updateElement(Long id, BaseElement updated) {
        BaseElement stored = getElement(id);
        if (!stored.getClass().equals(updated.getClass())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot change the Element type");
        }
        stored.updateFrom(updated);
        return repo.save(stored);
    }

    public void deleteElement(Long id) {
        getElement(id);
        repo.deleteById(id);
    }

    public Property addImage(Long propertyId, MultipartFile file) {
        BaseElement el = getElement(propertyId);
        String url = null;
        if (!(el instanceof Property p)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Images can only be added to properties");
        }
        try {
            url = imageStorage.store(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        p.addItem(new ImageProxy(url));
        return (Property) repo.save(p);
    }

    public Statistics getStatistics(Long id) {
        BaseElement element = getElement(id);
        StatisticsVisitor v = new StatisticsVisitor();
        element.accept(v);
        return v.getStatistics();
    }
    public Statistics getGlobalStatistics() {
        StatisticsVisitor v = new StatisticsVisitor();
        getAllElements().forEach(e -> e.accept(v));
        return v.getStatistics();
    }

    public BaseElement addElement(Long parentId, BaseElement child) {
        BaseElement parent = getElement(parentId);
        if (parent instanceof Zone zone) {
            zone.addElement(child);
        } else if (parent instanceof Property property) {
            property.addItem(child);
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return repo.save(parent);
    }
}
