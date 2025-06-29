package com.example.demo.backend.controllers;

import com.example.demo.backend.Dto.ProduitDTO;
import com.example.demo.backend.models.Produit;
import com.example.demo.backend.services.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProduitController {
    @Autowired
    private ProduitService produitService;

    @PostMapping("/api/produits/save")
    public Produit save(@RequestBody ProduitDTO produit) {
        // Vérification si le produit existe déjà par son nom
        Produit existingProduit = produitService.findByName(produit.getNom());
        if (existingProduit != null) {
            // Si le produit existe, on peut choisir de le mettre à jour ou de retourner une erreur
            // Ici, nous choisissons de retourner l'existant sans le modifier
            return existingProduit;
        }

        // Si le produit n'existe pas, on le sauvegarde
        return produitService.SaveProduit(produit);
    }
    @GetMapping("/api/produits/all")
    public List<Produit> getAllProduits() {
        return produitService.findAll();
    }
    @GetMapping("/api/produits/{id}")
    public Produit getProduitById(@PathVariable Long id) {
        return produitService.findById(id);
    }
    @DeleteMapping("/api/produits/delete/{id}")
    public void deleteProduit(@PathVariable Long id) {
        produitService.DeleteProduit(id);
    }
    // PUT - update produit
    @PutMapping("/update/{id}")
    public Produit updateProduit(@PathVariable Long id, @RequestBody ProduitDTO produitDto) {
        return produitService.UpdateProduit(id, produitDto);
    }
}
