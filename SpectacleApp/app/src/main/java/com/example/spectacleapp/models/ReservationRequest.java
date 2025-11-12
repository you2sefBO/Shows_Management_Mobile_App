package com.example.spectacleapp.models;

public class ReservationRequest {
    private Client client;
    private Long spectacleId; // ici on passe de int → Long
    private String categorie;

    public ReservationRequest(Client client, Long spectacleId, String categorie) {
        this.client = client;
        this.spectacleId = spectacleId;
        this.categorie = categorie;
    }

    public ReservationRequest(Long idSpec, int nbPlaces, String nomTest, String mail) {
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Long getSpectacleId() {
        return spectacleId;
    }

    public void setSpectacleId(Long spectacleId) {
        this.spectacleId = spectacleId;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }
}
