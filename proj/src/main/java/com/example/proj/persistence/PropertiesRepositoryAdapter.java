package com.example.proj.persistence;

import com.example.proj.model.Property;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PropertiesRepositoryAdapter implements CrudRepository<Property, Long> {
    private final PropertiesRepository propertiesRepository;

    public PropertiesRepositoryAdapter(PropertiesRepository propertiesRepository) {
        this.propertiesRepository = propertiesRepository;
    }

    @Override
    public Property save(Property property) {
        return propertiesRepository.save(property);
    }

    @Override
    public Optional<Property> findById(Long id) {
        return propertiesRepository.findById(id);
    }

    @Override
    public List<Property> findAll() {
        return propertiesRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        propertiesRepository.deleteById(id);
    }
}
