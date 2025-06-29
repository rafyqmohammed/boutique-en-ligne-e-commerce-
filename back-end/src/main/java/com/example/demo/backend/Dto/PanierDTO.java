package com.example.demo.backend.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data @NoArgsConstructor @AllArgsConstructor @ToString
public class PanierDTO {

    private String nomProduit;
    private int quantite;
    private double prixUnitaire;
    private  Long clientId;
}
