package com.example.demo.backend.controllers;

import com.example.demo.backend.models.Categorie;
import com.example.demo.backend.services.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CategorieController {
    @Autowired
    private CategorieService categorieService;

    @PostMapping("/api/categories/create")
    public ResponseEntity<Categorie> createCategorie(@RequestBody Categorie categorie) {
        Categorie createdCategorie = categorieService.saveCategorie(categorie);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategorie);
    }
    @GetMapping("/api/categories/getByNom")
    public ResponseEntity<Categorie> getCategorieByNom(@PathVariable String nom) {
        Categorie categorie = categorieService.getCategorieByNom(nom);
        if (categorie != null) {
            return ResponseEntity.ok(categorie);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/api/categories/getById")
    public ResponseEntity<Categorie> getCategorieById(@PathVariable Long id) {
        Categorie categorie = categorieService.getCategorieById(id);
        if (categorie != null) {
            return ResponseEntity.ok(categorie);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/api/categories/getAll")
    public ResponseEntity<Iterable<Categorie>> getAllCategories() {
        Iterable<Categorie> categories = categorieService.getAllCategories();
        return ResponseEntity.ok(categories);
    }
    @DeleteMapping("/api/categories/delete/{id}")
    public ResponseEntity<Void> deleteCategorie(@PathVariable Long id) {
        categorieService.deleteCategorie(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/api/categories/update/{id}")
    public ResponseEntity<Categorie> updateCategorie(@PathVariable Long id, @RequestBody Categorie categorie) {
        Categorie updatedCategorie = categorieService.updateCategorie(id, categorie);
        if (updatedCategorie != null) {
            return ResponseEntity.ok(updatedCategorie);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
