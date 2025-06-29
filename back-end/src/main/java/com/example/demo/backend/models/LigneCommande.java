package com.example.demo.backend.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.ToString;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @ToString
@Table(name = "ligne_commande")
public class LigneCommande {
    @EmbeddedId
    private LigneCommandeId ligneCommandeId;
    private int quantite;
    private double prixUnitaire;

    @JsonIgnore
    @ManyToOne
    @MapsId("commandeId")
    private Commande commande;

    @JsonIgnore
    @ManyToOne
    @MapsId("produitId")
    private Produit produit;

}
