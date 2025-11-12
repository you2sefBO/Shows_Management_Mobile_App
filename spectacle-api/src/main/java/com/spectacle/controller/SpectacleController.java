package com.spectacle.controller;

import com.spectacle.model.Spectacle;
import com.spectacle.service.SpectacleService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class SpectacleController {
    private final SpectacleService spectacleService;

    @GetMapping("/upcoming")
    public ResponseEntity<List<Spectacle>> getUpcomingSpectacles() {
        return ResponseEntity.ok(spectacleService.getUpcomingSpectacles());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Spectacle>> searchSpectacles(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @RequestParam(required = false) String type) {
        
        return ResponseEntity.ok(
            spectacleService.searchSpectacles(startDate, endDate, type)
        );
    }

    @GetMapping("/{id}/availability")
    public ResponseEntity<Integer> getAvailablePlaces(@PathVariable Integer id) {
        return ResponseEntity.ok(spectacleService.getAvailablePlaces(id));
    }
}