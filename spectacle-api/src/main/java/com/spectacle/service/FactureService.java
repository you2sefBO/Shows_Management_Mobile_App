package com.spectacle.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spectacle.model.Billet;
import com.spectacle.model.Facture;
import com.spectacle.model.Reservation;
import com.spectacle.repository.FactureRepository;

@Service
public class FactureService {
    
    @Autowired
    private FactureRepository factureRepository;

    public Facture generateFacture(Reservation reservation) {
        Facture facture = new Facture();

        facture.setNumeroFacture("FACT" + System.currentTimeMillis());
        facture.setDatePaiement(LocalDateTime.now());
        facture.setModePaiement(reservation.getModePaiement());
        facture.setPrixTotal(reservation.getPrixTotal());

        facture.setNomClient("Client inconnu");

        
        List<Billet> billets = reservation.getBillets();
        if (billets != null) {
            facture.setBillets(billets);
            facture.setNombrePlaces(billets.size());
        } else {
            facture.setNombrePlaces(reservation.getNbPlaces());
        }

        facture.setCheminPDF("/files/factures/" + facture.getNumeroFacture() + ".pdf");

        return factureRepository.save(facture);
    }
}
