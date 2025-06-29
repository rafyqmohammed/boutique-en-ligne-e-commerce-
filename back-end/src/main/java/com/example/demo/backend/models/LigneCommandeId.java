package com.example.demo.backend.models;

import jakarta.persistence.Embeddable;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
@Embeddable
public class LigneCommandeId {

    private Long commandeId;
    private Long produitId;

}
