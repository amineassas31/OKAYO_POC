package org.example.okayo_poc.repositories;
import org.example.okayo_poc.entities.ElementEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ElementRepository extends JpaRepository<ElementEntity, Integer> {
}
