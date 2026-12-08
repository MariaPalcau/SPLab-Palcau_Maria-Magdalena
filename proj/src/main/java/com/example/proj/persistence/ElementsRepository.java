package com.example.proj.persistence;
import com.example.proj.model.BaseElement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ElementsRepository extends JpaRepository<BaseElement, Long> {
}
