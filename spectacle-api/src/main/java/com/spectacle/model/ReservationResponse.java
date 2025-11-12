package com.spectacle.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Getter
@Setter
public class ReservationResponse {
	
    private int idReservation;
    private String numeroReservation;
    private LocalDateTime dateReservation;
    private String statut;
    private BigDecimal montantTotal;
    private ClientInfo client;
    private SpectacleInfo spectacle;

    @Getter
    @Setter
    public static class ClientInfo {
        private int id;
        private String nom;
        private String email;
        
        public ClientInfo(Client client) {
            this.id = client.getIdClt();
            this.nom = client.getNomClt();
            this.email = client.getEmail();
        }
    }

    @Getter
    @Setter
    public static class SpectacleInfo {
        private int id;
        private String titre;
        private String date;
        private String heureDebut;
        
        public SpectacleInfo(Spectacle spectacle) {
            this.id = spectacle.getIdSpec();
            this.titre = spectacle.getTitre();
            this.date = spectacle.getDateS().toString();
            this.heureDebut = spectacle.getHeureDebut().toString();
        }
    }


    public ReservationResponse(Reservation reservation) {
        this.idReservation = reservation.getId();
        this.numeroReservation = genererNumeroReservation(reservation);
        this.dateReservation = reservation.getDateReservation();
        this.statut = reservation.getStatut();
        this.montantTotal = calculerMontantTotal(reservation);
        this.client = new ClientInfo(reservation.getClient());
        this.spectacle = new SpectacleInfo(reservation.getSpectacle());
        
    }

    private String genererNumeroReservation(Reservation reservation) {
        return "RES-" + reservation.getId() + "-" 
            + reservation.getDateReservation().getDayOfYear();
    }

    private BigDecimal calculerMontantTotal(Reservation reservation) {
        return reservation.getBillets().stream()
        		.map(Billet::getPrixFinal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}