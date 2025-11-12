package com.spectacle.model;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name = "BILLET")
public class Billet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idBillet")
    private Integer id;
    
    @ManyToOne
    @JoinColumn(name = "idSpec", nullable = false)
    private Spectacle spectacle;
    
    @ManyToOne
    @JoinColumn(name = "idCategorie", nullable = false)
    private CategorieBillet categorie;
    
    @Column(name = "prixFinal", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixFinal;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Statut statut;

    
    @ManyToOne
    @JoinColumn(name = "idFacture")
    private Facture facture;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idReservation")
    private Reservation reservation;
    
    public enum Statut {
        disponible,
        réservé,
        vendu
    }

}

