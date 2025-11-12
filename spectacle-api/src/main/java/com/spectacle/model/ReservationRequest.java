package com.spectacle.model;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReservationRequest {
    
    private int idSpec;
    
    private int idCategorie;
    
    private Integer nbPlaces;
    
    private String nomClt;
    
    private String email;
    
    private List<CategorieQuantite> categories;
    
    @Getter
    @Setter
    public static class CategorieQuantite {
        private int idCategorie;

        private Integer quantite;
    }
}