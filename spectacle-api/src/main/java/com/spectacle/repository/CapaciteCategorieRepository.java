package com.spectacle.repository;

import com.spectacle.model.CapaciteCategorie;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import java.util.Optional;

@Repository
public interface CapaciteCategorieRepository extends JpaRepository<CapaciteCategorie, Long> {

    Optional<CapaciteCategorie> findBySpectacleIdAndCategorieId(int spectacleId, int categorieId);
    
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT cc FROM CapaciteCategorie cc WHERE cc.spectacle.id = :spectacleId AND cc.categorie.id = :categorieId")
    Optional<CapaciteCategorie> findBySpectacleIdAndCategorieIdWithLock(int spectacleId, int categorieId);
    
    @Modifying
    @Query("UPDATE CapaciteCategorie cc SET cc.quantiteVendue = cc.quantiteVendue + :quantite WHERE cc.id = :id AND (cc.quantiteVendue + :quantite) <= cc.quantiteMax")
    int incrementQuantiteVendue(int id, int quantite);
    
    @Query("SELECT cc.quantiteMax - cc.quantiteVendue FROM CapaciteCategorie cc WHERE cc.spectacle.id = :spectacleId AND cc.categorie.id = :categorieId")
    Optional<Integer> countPlacesDisponibles(int spectacleId, int categorieId);

}