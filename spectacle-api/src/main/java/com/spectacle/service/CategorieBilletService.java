package com.spectacle.service;

import com.spectacle.model.CategorieBillet;
import com.spectacle.repository.CategorieBilletRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
@RequiredArgsConstructor
public class CategorieBilletService {
    
    private final CategorieBilletRepository categorieBilletRepository;

    public List<CategorieBillet> getAllActiveCategories() {
        return categorieBilletRepository.findByActiveTrue();
    }

    public CategorieBillet getCategoryById(int id) {  
        return categorieBilletRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Catégorie avec ID " + id + " non trouvée"));
    }

    public CategorieBillet createCategory(CategorieBillet categorieBillet) {
        if (categorieBilletRepository.existsByNom(categorieBillet.getNom())) {
            throw new IllegalStateException("Une catégorie nommée '" + categorieBillet.getNom() + "' existe déjà");
        }
        validateCategory(categorieBillet);
        return categorieBilletRepository.save(categorieBillet);
    }

    public CategorieBillet updateCategory(int id, CategorieBillet updatedCategory) {  // Type int
        CategorieBillet existing = getCategoryById(id);
        
        if (!existing.getNom().equals(updatedCategory.getNom())) {
            if (categorieBilletRepository.existsByNom(updatedCategory.getNom())) {
                throw new IllegalStateException("Une catégorie nommée '" + updatedCategory.getNom() + "' existe déjà");
            }
        }
        
        validateCategory(updatedCategory);
        
        existing.setNom(updatedCategory.getNom());
        existing.setDescription(updatedCategory.getDescription());
        existing.setCoefficientPrix(updatedCategory.getCoefficientPrix());
        
        return categorieBilletRepository.save(existing);
    }

    public void disableCategory(int id) { 
        CategorieBillet category = getCategoryById(id);
        category.setActive(false);
        categorieBilletRepository.save(category);
    }

    private void validateCategory(CategorieBillet categorie) {
        if (categorie.getCoefficientPrix() == null || 
            categorie.getCoefficientPrix().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le coefficient de prix doit être positif");
        }
        if (categorie.getNom() == null || categorie.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de la catégorie est requis");
        }
    }
}