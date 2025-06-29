package com.example.demo.backend.repositories;

import com.example.demo.backend.models.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {
    //List<Produit> findByNomAll(String nom);
    Produit findByNom(String nom);
}
