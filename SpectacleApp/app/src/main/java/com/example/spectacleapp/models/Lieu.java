package com.example.spectacleapp.models;


import java.io.Serializable;

public class Lieu implements Serializable {
    private Long idLieu;
    private String nomLieu;
    private String adresse;
    private Integer capacite;
    private double latitude;
    private double longitude;

    public Lieu(Long idLieu, String nomLieu, String adresse, Integer capacite) {
        this.idLieu = idLieu;
        this.nomLieu = nomLieu;
        this.adresse = adresse;
        this.capacite = capacite;
    }

    public Long getIdLieu() {
        return idLieu;
    }

    public String getNomLieu() {
        return nomLieu;
    }

    public String getAdresse() {
        return adresse;
    }

    public Integer getCapacite() {
        return capacite;
    }

    public void setIdLieu(Long idLieu) {
        this.idLieu = idLieu;
    }

    public void setNomLieu(String nomLieu) {
        this.nomLieu = nomLieu;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setCapacite(Integer capacite) {
        this.capacite = capacite;
    }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}

