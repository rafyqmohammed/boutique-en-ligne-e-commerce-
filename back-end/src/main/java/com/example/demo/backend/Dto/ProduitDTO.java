package com.example.demo.backend.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data @NoArgsConstructor @AllArgsConstructor @ToString
public class ProduitDTO {

    private String nom;
    private String description;
    private double prix;
    private int stock;
    private String imageUrl;

    private Long categorieId;
}
