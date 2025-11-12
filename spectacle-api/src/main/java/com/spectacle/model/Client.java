package com.spectacle.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Client")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idClt")
    private int idClt;
    
    @Column(name = "nomClt",nullable = false, length = 30)
    private String nomClt;
    
    @Column(name = "prenomClt",nullable = false, length = 30)
    private String prenomClt;
    
    @Column(name = "tel",nullable = false, length = 15)
    private String tel;
    
    @Column(name = "email",nullable = false, length = 50, unique = true)
    private String email;
    
    @Column(name = "motP",nullable = false)
    private String motP;
    
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Reservation> reservations;
    
    
}

