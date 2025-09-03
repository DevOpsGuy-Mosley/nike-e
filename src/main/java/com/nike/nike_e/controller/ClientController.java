package com.nike.nike_e.controller;

import com.nike.nike_e.entity.Article;
import com.nike.nike_e.entity.Categorie;
import com.nike.nike_e.repository.ArticleRepository;
import com.nike.nike_e.repository.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ClientController {
    
    @Autowired
    private ArticleRepository articleRepository;
    
    @Autowired
    private CategorieRepository categorieRepository;
    
    @GetMapping("/")
    public String accueil(Model model, @RequestParam(required = false) Long categorieId, 
                         @RequestParam(required = false) String recherche) {
        
        // Récupérer toutes les catégories
        List<Categorie> categories = categorieRepository.findAllByOrderByNomAsc();
        model.addAttribute("categories", categories);
        
        // Récupérer les articles selon les critères
        List<Article> articles;
        if (categorieId != null) {
            articles = articleRepository.findByCategorieIdOrderByNomAsc(categorieId);
            model.addAttribute("categorieSelectionnee", categorieId);
        } else if (recherche != null && !recherche.trim().isEmpty()) {
            articles = articleRepository.findByNomContainingOrDescriptionContainingOrderByNomAsc(recherche);
            model.addAttribute("recherche", recherche);
        } else {
            articles = articleRepository.findAllByOrderByNomAsc();
        }
        
        model.addAttribute("articles", articles);
        return "client/accueil";
    }
}
