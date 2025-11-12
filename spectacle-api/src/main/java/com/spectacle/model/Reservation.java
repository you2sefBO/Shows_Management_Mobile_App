package com.spectacle.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "reservation")
public class Reservation {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idReservation")  
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClt", nullable = false) 
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSpec", nullable = false)  
    private Spectacle spectacle;

    @Column(name = "nbPlaces", nullable = false)  
    private Integer nbPlaces;
    
    @Column(name = "prixTotal", nullable = false, precision = 8, scale = 2)
    private BigDecimal prixTotal;

    @Column(name = "modePaiement", nullable = false, length = 20)
    private String modePaiement;
    
    @Column(name = "statut", nullable = false, length = 20)
    private String statut;

    @Column(name = "dateReservation", columnDefinition = "datetime DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime dateReservation;

    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL)
    private Facture facture;

    @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL)
    private List<Billet> billets;

}