package com.example.spectacleapp.models;

import java.io.Serializable;

public class Spectacle implements Serializable {
    private Long idSpec;
    private String titre;
    private String description;
    private String type;
    private double prix;
    private String dateS;
    private double h_debut;
    private double dureeS;
    private int imageUrl;
    private int nbrSpectateur;
    private Lieu lieu;


    public Lieu getLieu() {
        return lieu;
    }

    public int getNbrSpectateur() {
        return nbrSpectateur;
    }

    public double getDureeS() {
        return dureeS;
    }

    public double getH_debut() {
        return h_debut;
    }

    public String getDateS() {
        return dateS;
    }

    public String getTitre() {
        return titre;
    }

    public Long getIdSpec() {
        return idSpec;
    }

    public int getImageUrl() {
        return imageUrl;
    }

    public double getPrix() {
        return prix;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public void setNbrSpectateur(int nbrSpectateur) {
        this.nbrSpectateur = nbrSpectateur;
    }

    public void setDureeS(double dureeS) {
        this.dureeS = dureeS;
    }

    public void setH_debut(double h_debut) {
        this.h_debut = h_debut;
    }

    public void setDateS(String dateS) {
        this.dateS = dateS;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setIdSpec(Long idSpec) {
        this.idSpec = idSpec;
    }

    public void setImageUrl(int imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLieu(Lieu lieu) {
        this.lieu = lieu;
    }
}

