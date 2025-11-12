package com.spectacle.service;

import com.spectacle.model.Spectacle;
import com.spectacle.repository.SpectacleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SpectacleService {
    private final SpectacleRepository spectacleRepository;

    public List<Spectacle> getUpcomingSpectacles() {
        return spectacleRepository.findUpcomingSpectacles();
    }

    public Page<Spectacle> getSpectaclesByLieu(Integer lieuId, Pageable pageable) {
        return spectacleRepository.findByLieuId(lieuId, pageable);
    }

    public Optional<Spectacle> getSpectacleWithDetails(Integer id) {
        return spectacleRepository.findByIdWithDetails(id);
    }

    public List<Spectacle> searchSpectacles(LocalDate startDate, LocalDate endDate, String type) {
        return spectacleRepository.findByTypeAndDateBetween(type, startDate, endDate);
    }

    public Integer getAvailablePlaces(Integer spectacleId) {
        return spectacleRepository.countAvailablePlaces(spectacleId)
                .orElseThrow(() -> new RuntimeException("Spectacle non trouvé"));
    }

    @Transactional
    public Spectacle createSpectacle(Spectacle spectacle) {
        return spectacleRepository.save(spectacle);
    }

    @Transactional
    public void incrementSpectateurCount(int spectacleId) {
        spectacleRepository.incrementNbrSpectateur(spectacleId, 1);
    }

    public List<Spectacle> search(String query) {
        return spectacleRepository.fullTextSearch(query);
    }

    public List<Spectacle> searchSpectacles(Specification<Spectacle> spec) {
        return spectacleRepository.findAll(spec);
    }
}