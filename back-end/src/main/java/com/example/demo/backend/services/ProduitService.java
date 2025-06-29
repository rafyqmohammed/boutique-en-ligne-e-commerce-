package com.example.demo.backend.services;

import com.example.demo.backend.Dto.ProduitDTO;
import com.example.demo.backend.ExceptionPersonnalises.RessourceNotFoundException;
import com.example.demo.backend.models.Categorie;
import com.example.demo.backend.models.Produit;
import com.example.demo.backend.repositories.CategorieRepository;
import com.example.demo.backend.repositories.ProduitRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduitService {
    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private CategorieRepository categorieRepository;

    public List<Produit> findAll() {
        return produitRepository.findAll();
    }
    public Produit findById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RessourceNotFoundException("Produit avec ID " + id + " non trouvé"));
    }

    public Produit SaveProduit(ProduitDTO produitDto) {
        ModelMapper modelMapper = new ModelMapper();
        Produit produit = modelMapper.map(produitDto, Produit.class);

        // Sécurité : on s'assure de ne pas écraser un produit existant
        produit.setId(null);

        // Chargement de la catégorie
        Categorie categorie = categorieRepository.findById(produitDto.getCategorieId())
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée"));
        produit.setCategorie(categorie);

        return produitRepository.save(produit);
    }

    public void DeleteProduit(Long id) {
        if (!produitRepository.existsById(id)) {
            throw new RessourceNotFoundException("Produit avec ID " + id + " non trouvé pour suppression");
        }
        produitRepository.deleteById(id);
    }
    public Produit findByName(String nom) {
        return produitRepository.findByNom(nom);
    }
//    public List<Produit> findByName(String nom) {
//        return produitRepository.findByNomhAll(nom);
//    }


    public Produit UpdateProduit(Long id, ProduitDTO produitDto) {
        Produit existing = produitRepository.findById(id)
                .orElseThrow(() -> new RessourceNotFoundException("Produit avec ID " + id + " non trouvé"));

        existing.setNom(produitDto.getNom());
        existing.setDescription(produitDto.getDescription());
        existing.setPrix(produitDto.getPrix());
        existing.setStock(produitDto.getStock());
        existing.setImageUrl(produitDto.getImageUrl());

        Categorie categorie = categorieRepository.findById(produitDto.getCategorieId())
                .orElseThrow(() -> new RessourceNotFoundException("Catégorie avec ID " + produitDto.getCategorieId() + " non trouvée"));
        existing.setCategorie(categorie);

        return produitRepository.save(existing);
    }

//    public List<Produit> findByCategory(String category) {
//        return produitRepository.findByCategory(category);
//    }
//



}
