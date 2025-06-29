package com.example.demo.backend.services;

import com.example.demo.backend.Dto.PanierDTO;
import com.example.demo.backend.models.*;
import com.example.demo.backend.repositories.CommandeRepository;
import com.example.demo.backend.repositories.LigneCommandeRepository;
import com.example.demo.backend.repositories.ProduitRepository;
import com.example.demo.backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class CommandeService {
    @Autowired
    private CommandeRepository commandeRepository;
    @Autowired
    private LigneCommandeRepository ligneCommandeRepository;
    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private UserRepository userRepository;

    // saveCommande, findById, deleteCommande, updateCommande, getAllCommandes methods can be added here
    public Commande saveCommande(PanierDTO panierDTO) {
        // Créer une nouvelle commande
        Commande commande = new Commande();
        commande.setDateCommande(new Date());
        // Assurez-vous que le panierDTO contient l'ID du client
        User client = userRepository.findById(panierDTO.getClientId())
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));
        commande.setUser(client);
        //
        commandeRepository.save(commande);
        // Récupérer le produit par son nom
        // Assurez-vous que le panierDTO contient le nom du produit
        Long produitId = produitRepository.findByNom(panierDTO.getNomProduit()).getId();
        Long commandeId = commande.getId();
        // Créer une nouvelle ligne de commande Id
        LigneCommandeId ligneCommandeId = new LigneCommandeId();
        // Associer la ligne de commande Id à la commandeId et au produitId
        ligneCommandeId.setProduitId(produitId);
        ligneCommandeId.setCommandeId(commandeId);

        //recuperer les valeurs du panierDTO
        int quantite = panierDTO.getQuantite();
        double prixUnitaire = panierDTO.getPrixUnitaire();
        // Créer une nouvelle ligne de commande
        LigneCommande ligneCommande = new LigneCommande();
        ligneCommande.setLigneCommandeId(ligneCommandeId);
        ligneCommande.setQuantite(quantite);
        ligneCommande.setPrixUnitaire(prixUnitaire);
        ligneCommande.setCommande(commande);
        ligneCommande.setProduit(produitRepository.findById(produitId).orElse(null));

        // Enregistrer la ligne de commande
        ligneCommandeRepository.save(ligneCommande);
        // Retourner la commande avec les lignes de commande associées
        return commande;


    }

}
