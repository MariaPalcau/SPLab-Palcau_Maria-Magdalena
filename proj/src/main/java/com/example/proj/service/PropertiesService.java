package com.example.proj.service;

import com.example.proj.model.Property;
import com.example.proj.persistence.CrudRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PropertiesService {
    private final CrudRepository<Property, Long> repo;

    public PropertiesService(CrudRepository<Property, Long> repo) {
        this.repo = repo;
    }

    public List<Property> getAllProperties() { return repo.findAll(); }

    public Property getProperty(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Property not found"));
    }

    public Property createProperty(Property p) { return repo.save(p); }

    public Property updateProperty(Long id, Property updated) {
        Property stored = getProperty(id);
        if (!stored.getClass().equals(updated.getClass())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot change the property type");
        }
        stored.updateFrom(updated);
        return repo.save(stored);
    }

    public void deleteProperty(Long id) {
        getProperty(id);
        repo.deleteById(id);
    }
}
