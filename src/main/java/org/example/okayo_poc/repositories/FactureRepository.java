package org.example.okayo_poc.repositories;
import org.example.okayo_poc.entities.FactureEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FactureRepository extends JpaRepository<FactureEntity, Integer> {
}
