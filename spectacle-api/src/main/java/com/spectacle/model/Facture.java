package com.spectacle.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name = "facture")  
public class Facture {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idFacture")
    private Integer id;

    @Column(name = "numeroFacture", nullable = false, unique = true, length = 30)
    private String numeroFacture;

    @Column(name = "nomClient", nullable = false, length = 200)
    private String nomClient;

    @Column(name = "spectacle", nullable = false, length = 255)
    private String spectacle;

    @Column(name = "nombre_places", nullable = false)
    private Integer nombrePlaces;

    @Column(name = "prixTotal", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixTotal;

    @Column(name = "modePaiement", nullable = false, length = 20)
    private String modePaiement;

    @Column(name = "datePaiement", nullable = false)
    private LocalDateTime datePaiement;

    @Column(name = "cheminPDF", length = 255)
    private String cheminPDF;

    @OneToOne
    @JoinColumn(name = "idReservation", nullable = false)
    private Reservation reservation;

    @OneToMany(mappedBy = "facture")  
    private List<Billet> billets;

}