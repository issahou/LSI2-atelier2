package com.ecommerce.service;

import com.ecommerce.dao.ProduitDAO;
import com.ecommerce.entity.Produit;
import com.ecommerce.util.DataInitializer;
import java.util.List;

public class ProduitService {

    private ProduitDAO produitDAO;

    public ProduitService() {
        this.produitDAO = new ProduitDAO();

        // Initialiser les données au premier appel
        DataInitializer.initialize();
    }

    // ... le reste de votre code existant
    public List<Produit> getAllProduits() {
        return produitDAO.findAll();
    }

    public Produit getProduitById(Long id) {
        return produitDAO.findById(id);
    }

    public List<Produit> getProduitsByCategorie(Long categorieId) {
        return produitDAO.findByCategorie(categorieId);
    }

    public List<Produit> searchProduits(String nom) {
        return produitDAO.searchByName(nom);
    }

    public Produit createProduit(Produit produit) {
        return produitDAO.create(produit);
    }

    public Produit updateProduit(Produit produit) {
        return produitDAO.update(produit);
    }

    public void deleteProduit(Long id) {
        produitDAO.delete(id);
    }
}