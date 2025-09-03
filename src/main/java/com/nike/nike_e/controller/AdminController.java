package com.nike.nike_e.controller;

import com.nike.nike_e.entity.Article;
import com.nike.nike_e.entity.Categorie;
import com.nike.nike_e.repository.ArticleRepository;
import com.nike.nike_e.repository.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private ArticleRepository articleRepository;
    
    @Autowired
    private CategorieRepository categorieRepository;
    
    @GetMapping
    public String admin(Model model) {
        List<Article> articles = articleRepository.findAllByOrderByNomAsc();
        List<Categorie> categories = categorieRepository.findAllByOrderByNomAsc();
        
        model.addAttribute("articles", articles);
        model.addAttribute("categories", categories);
        model.addAttribute("nouvelArticle", new Article());
        
        return "admin/dashboard";
    }
    
    @PostMapping("/articles")
    public String ajouterArticle(@ModelAttribute Article article, 
                                @RequestParam Long categorieId,
                                RedirectAttributes redirectAttributes) {
        try {
            Categorie categorie = categorieRepository.findById(categorieId)
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée"));
            
            article.setCategorie(categorie);
            articleRepository.save(article);
            
            redirectAttributes.addFlashAttribute("success", "Article ajouté avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout de l'article : " + e.getMessage());
        }
        
        return "redirect:/admin";
    }
    

    
    @PostMapping("/articles/{id}/supprimer")
    public String supprimerArticle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            articleRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Article supprimé avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression de l'article : " + e.getMessage());
        }
        
        return "redirect:/admin";
    }
}
