package com.spectacle.model;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "categorie_billet")
@Getter
@Setter
public class CategorieBillet {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCategorie")
    private int id;
    
    @Column(name = "nomCategorie",nullable = false, length = 50)
    private String nom;
    
    @Column(name = "description",length = 100)
    private String description;
    
    @Column(name = "coefficientPrix",nullable = false, precision = 3, scale = 2)
    private BigDecimal coefficientPrix;
    
    @Column(nullable = false)
    private Boolean active = Boolean.TRUE;
    
    @OneToMany(mappedBy = "categorie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CapaciteCategorie> capacites;
    
    public BigDecimal calculerPrix(BigDecimal prixBase) {
        if (prixBase == null || coefficientPrix == null) {
            throw new IllegalArgumentException("Prix de base et coefficient ne peuvent pas être null");
        }
        return prixBase.multiply(coefficientPrix);
    }
}