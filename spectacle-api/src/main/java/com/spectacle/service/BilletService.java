package com.spectacle.service;

import com.spectacle.model.*;
import com.spectacle.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.NoSuchElementException;

@Service
@Transactional
@RequiredArgsConstructor
public class BilletService {
    private final SpectacleRepository spectacleRepo;
    private final BilletRepository billetRepo;
    private final CapaciteCategorieRepository capaciteRepo;
    private final CategorieBilletRepository categorieRepo;

    public Billet reserverBillet(int idSpec, int idCategorie, int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive");
        }

        CapaciteCategorie capacite = capaciteRepo.findBySpectacleIdAndCategorieId(idSpec, idCategorie)
            .orElseThrow(() -> new NoSuchElementException("Configuration de catégorie introuvable"));

        if (capacite.getQuantiteVendue() + quantite > capacite.getQuantiteMax()) {
            throw new IllegalStateException("Capacité maximale atteinte pour cette catégorie");
        }

        Spectacle spectacle = spectacleRepo.findById(idSpec)
            .orElseThrow(() -> new NoSuchElementException("Spectacle introuvable"));

        CategorieBillet categorie = categorieRepo.findById(idCategorie)
            .orElseThrow(() -> new NoSuchElementException("Catégorie introuvable"));

        BigDecimal prixFinal = spectacle.getPrix().multiply(categorie.getCoefficientPrix());

        capacite.setQuantiteVendue(capacite.getQuantiteVendue() + quantite);
        capaciteRepo.save(capacite);

        Billet billet = new Billet();
        billet.setSpectacle(spectacle);
        billet.setCategorie(categorie);
        billet.setPrixFinal(prixFinal);
        billet.setStatut(Billet.Statut.réservé); // enum, pas string

        return billetRepo.save(billet);
    }

}