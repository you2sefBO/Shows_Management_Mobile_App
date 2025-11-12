package com.example.spectacleapp.models;

import java.time.LocalDateTime;

public class Facture {

    String numeroFacture;
    private String nomClient;
    private String spectacle;
    private int nombrePlaces;
    private double prixTotal;
    private String modePaiement;
    private LocalDateTime datePaiement;

    public Facture(String numeroFacture,String nomClient, String spectacle, int nombrePlaces, double prixTotal, String modePaiement, LocalDateTime datePaiement) {
        this.numeroFacture=numeroFacture;
        this.nomClient = nomClient;
        this.spectacle = spectacle;
        this.nombrePlaces = nombrePlaces;
        this.prixTotal = prixTotal;
        this.modePaiement = modePaiement;
        this.datePaiement = datePaiement;
    }

    public String getNumeroFacture() {
        return numeroFacture;
    }

    public String getNomClient() {
        return nomClient;
    }

    public String getSpectacle() {
        return spectacle;
    }

    public int getNombrePlaces() {
        return nombrePlaces;
    }

    public double getPrixTotal() {
        return prixTotal;
    }

    public String getModePaiement() {
        return modePaiement;
    }

    public LocalDateTime getDatePaiement() {
        return datePaiement;
    }

    public void setNumeroFacture(String numeroFacture) {
        this.numeroFacture = numeroFacture;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public void setSpectacle(String spectacle) {
        this.spectacle = spectacle;
    }

    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    public void setPrixTotal(double prixTotal) {
        this.prixTotal = prixTotal;
    }

    public void setModePaiement(String modePaiement) {
        this.modePaiement = modePaiement;
    }

    public void setDatePaiement(LocalDateTime datePaiement) {
        this.datePaiement = datePaiement;
    }
}
