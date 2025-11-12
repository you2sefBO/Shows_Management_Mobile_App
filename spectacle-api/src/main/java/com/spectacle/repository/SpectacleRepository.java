package com.spectacle.repository;

import com.spectacle.model.Spectacle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SpectacleRepository extends JpaRepository<Spectacle, Integer>, JpaSpecificationExecutor<Spectacle> {

    @Query("SELECT s FROM Spectacle s WHERE s.dateS >= CURRENT_DATE ORDER BY s.dateS, s.h_debut")
    List<Spectacle> findUpcomingSpectacles();

    Page<Spectacle> findByLieuId(Integer lieuId, Pageable pageable);

    List<Spectacle> findByType(String type);

    @Query("SELECT s FROM Spectacle s WHERE s.dateS BETWEEN :startDate AND :endDate AND (:type IS NULL OR s.type = :type)")
    List<Spectacle> findByTypeAndDateBetween(@Param("type") String type, 
                                           @Param("startDate") LocalDate startDate,
                                           @Param("endDate") LocalDate endDate);

    @Query("SELECT s FROM Spectacle s LEFT JOIN FETCH s.lieu LEFT JOIN FETCH s.billets WHERE s.idSpec = :id")
    Optional<Spectacle> findByIdWithDetails(@Param("id") Integer id);

    @Query("SELECT s.capaciteTotale - COALESCE(SUM(r.nbPlaces), 0) FROM Spectacle s " +
           "LEFT JOIN s.reservations r WHERE s.idSpec = :spectacleId GROUP BY s.capaciteTotale")
    Optional<Integer> countAvailablePlaces(@Param("spectacleId") Integer spectacleId);
    @Query("SELECT s FROM Spectacle s WHERE s.capaciteTotale - " +
           "(SELECT COALESCE(SUM(r.nbPlaces), 0) FROM Reservation r WHERE r.spectacle.id = s.id) >= :minPlaces")
    List<Spectacle> findWithMinAvailablePlaces(@Param("minPlaces") int minPlaces);

    @Modifying
    @Query("UPDATE Spectacle s SET s.nbrSpectateur = s.nbrSpectateur + :increment WHERE s.id = :id")
    void incrementNbrSpectateur(@Param("id") int id, @Param("increment") int increment);

    @Query(value = "SELECT * FROM spectacle WHERE MATCH(titre, description) AGAINST(:query IN NATURAL LANGUAGE MODE)", 
           nativeQuery = true)
    List<Spectacle> fullTextSearch(@Param("query") String query);
}