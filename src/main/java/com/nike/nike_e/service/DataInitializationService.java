package com.nike.nike_e.service;

import com.nike.nike_e.entity.Categorie;
import com.nike.nike_e.repository.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class DataInitializationService implements CommandLineRunner {
    
    @Autowired
    private CategorieRepository categorieRepository;
    
    @Override
    public void run(String... args) throws Exception {
        initializeCategories();
    }
    
    private void initializeCategories() {
        // Vérifier si les catégories existent déjà
        if (categorieRepository.count() == 0) {
            // Créer les catégories par défaut
            Categorie homme = new Categorie("Homme", "Chaussures et vêtements pour hommes");
            Categorie femme = new Categorie("Femme", "Chaussures et vêtements pour femmes");
            Categorie enfant = new Categorie("Enfant", "Chaussures et vêtements pour enfants");
            
            categorieRepository.save(homme);
            categorieRepository.save(femme);
            categorieRepository.save(enfant);
            
            System.out.println("Catégories initialisées : Homme, Femme, Enfant");
        }
    }
}
