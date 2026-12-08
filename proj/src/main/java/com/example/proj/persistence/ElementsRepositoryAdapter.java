package com.example.proj.persistence;

import com.example.proj.model.BaseElement;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ElementsRepositoryAdapter implements CrudRepository<BaseElement, Long> {
    private final ElementsRepository repo;

    public ElementsRepositoryAdapter(ElementsRepository repo) {
        this.repo = repo;
    }

    @Override
    public BaseElement save(BaseElement e) {
        return repo.save(e);
    }

    @Override
    public Optional<BaseElement> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<BaseElement> findAll() {
        return repo.findAll();
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
