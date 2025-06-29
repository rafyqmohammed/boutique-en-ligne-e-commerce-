package com.example.demo.backend.services;

import com.example.demo.backend.models.Categorie;
import com.example.demo.backend.repositories.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieService {
    @Autowired
    private CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }
    public Categorie findByNom(String nom) {
        return categorieRepository.findByNom(nom);
    }
    public Categorie saveCategorie(Categorie categorie) {
        return categorieRepository.save(categorie);
    }
    public Categorie findById(Long id) {
        return categorieRepository.findById(id).orElse(null);
    }
    public void deleteCategorie(Long id) {
        categorieRepository.deleteById(id);
    }
    public Categorie updateCategorie(Long id, Categorie categorie) {
        Categorie existingCategorie = findById(id);
        if (existingCategorie != null) {
            existingCategorie.setNom(categorie.getNom());
            return categorieRepository.save(existingCategorie);
        }
        return null; // or throw an exception if preferred
    }

    public Categorie getCategorieById(Long id) {
        return categorieRepository.findById(id).orElse(null);
    }
    public Categorie getCategorieByNom(String nom) {
        return categorieRepository.findByNom(nom);
    }
    public void deleteCategorieByNom(String nom) {
        Categorie categorie = getCategorieByNom(nom);
        if (categorie != null) {
            categorieRepository.delete(categorie);
        }
    }
    public List<Categorie> getAllCategories() {
        return categorieRepository.findAll();
    }


}
