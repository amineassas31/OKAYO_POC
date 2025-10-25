package org.example.okayo_poc.repositories;
import org.example.okayo_poc.entities.TvaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TvaRepository extends JpaRepository<TvaEntity, Integer> {
}
