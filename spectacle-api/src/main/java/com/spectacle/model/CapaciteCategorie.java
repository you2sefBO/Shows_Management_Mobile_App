package com.spectacle.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "CapaciteCategorie")
public class CapaciteCategorie {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idConfig")
    private int id;
    
    @ManyToOne
    @JoinColumn(name = "idSpec", nullable = false)
    private Spectacle spectacle;
    
    @ManyToOne
    @JoinColumn(name = "idCategorie", nullable = false)
    private CategorieBillet categorie;
    
    @Column(name = "quantiteMax",nullable = false)
    private Integer quantiteMax;
    
    @Column(name = "quantiteVendue",nullable = false)
    private Integer quantiteVendue = 0;
    
    @Version
    private Long version; 
    
    public Integer getPlacesDisponibles() {
        return quantiteMax - quantiteVendue;
    }
}