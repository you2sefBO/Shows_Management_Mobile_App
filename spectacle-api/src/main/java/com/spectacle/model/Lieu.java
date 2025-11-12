package com.spectacle.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "lieu")
public class Lieu {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idLieu")
    private int idLieu;
    
    @Column(name="NomLieu" ,nullable = false, length = 50)
    private String nomLieu;
    
    @Column(name="Adresse" ,nullable = false, length = 100)
    private String adresse;
    
    @Column(name="capacite" ,nullable = false)
    private Integer capacite;
    
}

