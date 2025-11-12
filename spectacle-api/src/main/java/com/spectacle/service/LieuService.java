package com.spectacle.service;

import com.spectacle.model.Lieu;
import com.spectacle.repository.LieuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LieuService {
	@Autowired
    private LieuRepository lieuRepository;

    public List<Lieu> getAllLieux() {
        return lieuRepository.findAll();
    }

    public Optional<Lieu> getLieuById(Long id) {
        return lieuRepository.findById(id);
    }

    public Lieu addLieu(Lieu lieu) {
        return lieuRepository.save(lieu);
    }

    public void deleteLieu(Long id) {
        lieuRepository.deleteById(id);
    }
}
