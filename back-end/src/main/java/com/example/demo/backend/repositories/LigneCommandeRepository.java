package com.example.demo.backend.repositories;

import com.example.demo.backend.models.LigneCommande;
import com.example.demo.backend.models.LigneCommandeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LigneCommandeRepository extends JpaRepository<LigneCommande, LigneCommandeId> {
}
