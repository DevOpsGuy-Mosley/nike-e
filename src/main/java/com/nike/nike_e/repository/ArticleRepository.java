package com.nike.nike_e.repository;

import com.nike.nike_e.entity.Article;
import com.nike.nike_e.entity.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findAllByOrderByNomAsc();
    
    List<Article> findByCategorieOrderByNomAsc(Categorie categorie);
    
    @Query("SELECT a FROM Article a WHERE a.categorie.id = :categorieId ORDER BY a.nom ASC")
    List<Article> findByCategorieIdOrderByNomAsc(@Param("categorieId") Long categorieId);
    
    @Query("SELECT a FROM Article a WHERE a.nom LIKE %:nom% OR a.description LIKE %:nom% ORDER BY a.nom ASC")
    List<Article> findByNomContainingOrDescriptionContainingOrderByNomAsc(@Param("nom") String nom);
}
