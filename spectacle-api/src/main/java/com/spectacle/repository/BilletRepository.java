package com.spectacle.repository;

import com.spectacle.model.Billet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BilletRepository extends JpaRepository<Billet, Integer> {
    
}