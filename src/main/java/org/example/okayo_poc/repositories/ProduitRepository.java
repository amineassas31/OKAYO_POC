package org.example.okayo_poc.repositories;
import org.example.okayo_poc.entities.ProduitEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<ProduitEntity, Integer> {
}
