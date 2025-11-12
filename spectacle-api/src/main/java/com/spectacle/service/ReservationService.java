package com.spectacle.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.stereotype.Service;

import com.spectacle.model.Billet;
import com.spectacle.model.CapaciteCategorie;
import com.spectacle.model.Client;
import com.spectacle.model.Reservation;
import com.spectacle.model.ReservationRequest;
import com.spectacle.model.ReservationResponse;
import com.spectacle.model.Spectacle;
import com.spectacle.repository.CapaciteCategorieRepository;
import com.spectacle.repository.ClientRepository;
import com.spectacle.repository.ReservationRepository;
import com.spectacle.repository.SpectacleRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ReservationService {
    private final ClientRepository clientRepository;
    private final SpectacleRepository spectacleRepository;
    private final BilletService billetService;
    private final ReservationRepository reservationRepository;
    private final CapaciteCategorieRepository capaciteCategorieRepository;

    public ReservationResponse createReservation(ReservationRequest request) {
       
        
        Client client = trouverOuCreerClient(request);
        Spectacle spectacle = trouverSpectacle(request.getIdSpec());
        verifierDisponibilite(spectacle, request);
        
        Reservation reservation = buildReservation(client, spectacle);
        List<Billet> billets = processBillets(request, reservation);
        
        reservation.setBillets(billets);
        reservation.setPrixTotal(calculerPrixTotal(billets));
        
        Reservation savedReservation = reservationRepository.save(reservation);
        return buildResponse(savedReservation);
    }

    private Client trouverOuCreerClient(ReservationRequest request) {
        return clientRepository.findByEmail(request.getEmail())
            .orElseGet(() -> {
                Client newClient = new Client();
                newClient.setNomClt(request.getNomClt());
                newClient.setEmail(request.getEmail());
                return clientRepository.save(newClient);
            });
    }

    private Spectacle trouverSpectacle(int idSpec) {
        return spectacleRepository.findById(idSpec)
            .orElseThrow(() -> new NoSuchElementException("Spectacle non trouvé"));
    }

    private void verifierDisponibilite(Spectacle spectacle, ReservationRequest request) {
        request.getCategories().forEach(cat -> {
            CapaciteCategorie capacite = capaciteCategorieRepository
                .findBySpectacleIdAndCategorieId(spectacle.getIdSpec(), cat.getIdCategorie())
                .orElseThrow(() -> new IllegalStateException("Catégorie non disponible"));
            
            if (capacite.getQuantiteMax() < cat.getQuantite()) {
                throw new IllegalStateException("Pas assez de places disponibles");
            }
        });
    }

    private Reservation buildReservation(Client client, Spectacle spectacle) {
        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setSpectacle(spectacle);
        reservation.setDateReservation(LocalDateTime.now());
        reservation.setStatut("CONFIRMEE");
        return reservation;
    }

    private List<Billet> processBillets(ReservationRequest request, Reservation reservation) {
        return request.getCategories().stream()
            .flatMap(cat -> IntStream.range(0, cat.getQuantite())
                .mapToObj(i -> {
                    Billet billet = billetService.reserverBillet(
                        request.getIdSpec(),
                        cat.getIdCategorie(),
                        1);
                    billet.setReservation(reservation);
                    return billet;
                }))
            .collect(Collectors.toList());
    }

    private BigDecimal calculerPrixTotal(List<Billet> billets) {
        return billets.stream()
            .map(Billet::getPrixFinal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private ReservationResponse buildResponse(Reservation reservation) {
        return new ReservationResponse(reservation);
    }
}