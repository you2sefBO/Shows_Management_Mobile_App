package com.spectacle.controller;

import com.spectacle.model.CategorieBillet;
import com.spectacle.service.CategorieBilletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategorieBilletController {

    private final CategorieBilletService categorieBilletService;

    public CategorieBilletController(CategorieBilletService categorieBilletService) {
        this.categorieBilletService = categorieBilletService;
    }

    @GetMapping
    public ResponseEntity<List<CategorieBillet>> getAllCategories() {
        return ResponseEntity.ok(categorieBilletService.getAllActiveCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategorieBillet> getCategoryById(@PathVariable int id) {  // Type int
        return ResponseEntity.ok(categorieBilletService.getCategoryById(id));
    }

    @PostMapping
    public ResponseEntity<CategorieBillet> createCategory(@RequestBody CategorieBillet categorieBillet) {
        return ResponseEntity.ok(categorieBilletService.createCategory(categorieBillet));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategorieBillet> updateCategory(
            @PathVariable int id, 
            @RequestBody CategorieBillet categorieBillet) {
        return ResponseEntity.ok(categorieBilletService.updateCategory(id, categorieBillet));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> disableCategory(@PathVariable int id) {  // Type int
        categorieBilletService.disableCategory(id);
        return ResponseEntity.noContent().build();
    }
}