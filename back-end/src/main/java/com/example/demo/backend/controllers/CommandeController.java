package com.example.demo.backend.controllers;

import com.example.demo.backend.Dto.PanierDTO;
import com.example.demo.backend.models.Commande;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.backend.services.CommandeService;

@RestController
public class CommandeController {
    @Autowired
    private CommandeService commandeService;

    // save commande
    @PostMapping("/api/commandes/save")
    public Commande saveCommande(@RequestBody PanierDTO panierDTO) {
        return commandeService.saveCommande(panierDTO);
    }

}
