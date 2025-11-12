package com.spectacle.repository;

import com.spectacle.model.CategorieBillet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategorieBilletRepository extends JpaRepository<CategorieBillet, Integer> {  // Type Integer pour int
    
    Optional<CategorieBillet> findByNom(String nom);
    
    boolean existsByNom(String nom);
    
    List<CategorieBillet> findByNomContainingIgnoreCase(String terme);
    
    List<CategorieBillet> findByActiveTrue();
    
    List<CategorieBillet> findByCoefficientPrixGreaterThan(Double coefficient);
    
    @Query("SELECT cb.nom, COUNT(b.id) FROM CategorieBillet cb LEFT JOIN cb.billets b GROUP BY cb.nom")
    List<Object[]> countBilletsParCategorie();
}