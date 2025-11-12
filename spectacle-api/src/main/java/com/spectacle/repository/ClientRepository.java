package com.spectacle.repository;


import com.spectacle.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    @Query("SELECT c FROM Client c LEFT JOIN FETCH c.reservations WHERE c.email = :email")
    Optional<Client> findByEmailWithReservations(String email);
}