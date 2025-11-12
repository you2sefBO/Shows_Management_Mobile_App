package com.spectacle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spectacle.model.Facture;

@Repository
public interface FactureRepository extends JpaRepository<Facture, Long> {
}