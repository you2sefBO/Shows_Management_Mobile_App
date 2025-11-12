package com.spectacle.controller;

import com.spectacle.model.Billet;
import com.spectacle.model.ReservationRequest;
import com.spectacle.service.BilletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/billets")
@RequiredArgsConstructor
public class BilletController {
    private final BilletService billetService;

    @PostMapping("/reserver")
    public ResponseEntity<?> reserverBillet(@RequestBody ReservationRequest request) {
        try {
            Billet billet = billetService.reserverBillet(
                request.getIdSpec(),
                request.getIdCategorie(),
                request.getNbPlaces()
            );
            return ResponseEntity.ok(billet);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}