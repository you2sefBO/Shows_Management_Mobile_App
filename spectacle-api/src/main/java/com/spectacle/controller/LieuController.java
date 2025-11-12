package com.spectacle.controller;

import com.spectacle.model.Lieu;
import com.spectacle.service.LieuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Lieu")
@CrossOrigin(origins = "*")

public class LieuController {
	@Autowired
    private LieuService lieuService;

    @GetMapping
    public List<Lieu> getAllLieux() {
        return lieuService.getAllLieux();
    }

    @GetMapping("/{id}")
    public Lieu getLieuById(@PathVariable Long id) {
        return lieuService.getLieuById(id).orElse(null);
    }

    @PostMapping
    public Lieu addLieu(@RequestBody Lieu lieu) {
        return lieuService.addLieu(lieu);
    }

    @DeleteMapping("/{id}")
    public void deleteLieu(@PathVariable Long id) {
        lieuService.deleteLieu(id);
    }
}
