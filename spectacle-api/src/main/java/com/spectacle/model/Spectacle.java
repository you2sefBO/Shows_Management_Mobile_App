package com.spectacle.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.hibernate.annotations.Check;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Spectacle")  
@Check(constraints = "dureeS BETWEEN 1 AND 4")
public class Spectacle {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idSpec")  
    private Integer idSpec;
    
    @Column(name = "Titre", nullable = false, length = 50) 
    private String titre;
    
    @Column(name = "description",length = 250)
    private String description;
    
    @Column(name = "type",length = 20)
    private String type;
    
    @Column(name = "dateS", nullable = false)
    private LocalDate dateS;
    
    @Column(name = "h_debut", nullable = false)
    private LocalTime heureDebut;
    
    @Column(name = "dureeS", nullable = false, precision = 4, scale = 2)
    private BigDecimal duree;
    
    @Column(name = "nbrSpectateur", nullable = false)
    private Integer nombreSpectateurs;
    
    @Column(name = "prix",nullable = false, precision = 4, scale = 2)
    private BigDecimal prix;
    
    @Column(name = "imageUrl", length = 255)
    private String imageUrl;
    
    @ManyToOne
    @JoinColumn(name = "idLieu", nullable = false)
    private Lieu lieu;
    
    @OneToMany(mappedBy = "spectacle")
    private List<Reservation> reservations;
}
