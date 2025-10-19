package com.ecommerce.service;

import com.ecommerce.dao.PanierDAO;
import com.ecommerce.dao.ProduitDAO;
import com.ecommerce.entity.Panier;
import com.ecommerce.entity.Produit;
import com.ecommerce.util.DataInitializer;


public class PanierService {

    private PanierDAO panierDAO;
    private ProduitDAO produitDAO;
    private static boolean dataInitialized = false;

    public PanierService() {
        this.panierDAO = new PanierDAO();
        this.produitDAO = new ProduitDAO();

        // Initialiser les données au premier appel
        initializeData();
    }

    public PanierService(PanierDAO panierDAO, ProduitDAO produitDAO) {
        this.panierDAO = panierDAO;
        this.produitDAO = produitDAO;

        // Initialiser les données au premier appel
        initializeData();
    }

    /**
     * Initialise les données une seule fois
     */
    private synchronized void initializeData() {
        if (!dataInitialized) {
            DataInitializer.initialize();
            dataInitialized = true;
        }
    }

    public Panier getPanierByInternaute(Long internauteId) {
        Panier panier = panierDAO.findByInternaute(internauteId);
        if (panier == null) {
            // Créer un nouveau panier si nécessaire
            // Pour l'instant, retourner un nouveau panier vide
            panier = new Panier();
        }
        return panier;
    }

    public void ajouterProduitAuPanier(Long panierId, Long produitId, int quantite) {
        Panier panier = panierDAO.findById(panierId);
        Produit produit = produitDAO.findById(produitId);

        if (panier != null && produit != null) {
            // Vérifier le stock disponible
            if (produit.getStock() != null && quantite <= produit.getStock()) {
                panier.ajouterProduit(produit, quantite);
                panierDAO.update(panier);
            } else {
                throw new IllegalArgumentException("Stock insuffisant pour le produit: " + produit.getNom());
            }
        } else {
            throw new IllegalArgumentException("Panier ou produit non trouvé");
        }
    }

    /**
     * Ajoute un produit au panier avec gestion de session (pour utilisation web)
     */
    public void ajouterProduitAuPanierSession(Panier panier, Long produitId, int quantite) {
        Produit produit = produitDAO.findById(produitId);

        if (produit != null) {
            // Vérifier le stock disponible
            if (produit.getStock() != null && quantite <= produit.getStock()) {
                panier.ajouterProduit(produit, quantite);
                // Pas besoin de sauvegarder en base pour le panier en session
            } else {
                throw new IllegalArgumentException("Stock insuffisant pour le produit: " + produit.getNom());
            }
        } else {
            throw new IllegalArgumentException("Produit non trouvé avec l'ID: " + produitId);
        }
    }

    public void supprimerProduitDuPanier(Long panierId, Long produitId) {
        Panier panier = panierDAO.findById(panierId);
        if (panier != null) {
            panier.supprimerProduit(produitId);
            panierDAO.update(panier);
        }
    }

    /**
     * Supprime un produit du panier avec gestion de session
     */
    public void supprimerProduitDuPanierSession(Panier panier, Long produitId) {
        if (panier != null) {
            panier.supprimerProduit(produitId);
            // Pas besoin de sauvegarder en base pour le panier en session
        }
    }

    public void viderPanier(Long panierId) {
        Panier panier = panierDAO.findById(panierId);
        if (panier != null) {
            panier.viderPanier();
            panierDAO.update(panier);
        }
    }

    /**
     * Vide le panier avec gestion de session
     */
    public void viderPanierSession(Panier panier) {
        if (panier != null) {
            panier.viderPanier();
            // Pas besoin de sauvegarder en base pour le panier en session
        }
    }

    /**
     * Met à jour la quantité d'un produit dans le panier
     */
    public void mettreAJourQuantite(Long panierId, Long produitId, int nouvelleQuantite) {
        Panier panier = panierDAO.findById(panierId);
        Produit produit = produitDAO.findById(produitId);

        if (panier != null && produit != null) {
            // Vérifier le stock disponible
            if (produit.getStock() != null && nouvelleQuantite <= produit.getStock()) {
                // Supprimer l'ancienne ligne et ajouter avec la nouvelle quantité
                panier.supprimerProduit(produitId);
                panier.ajouterProduit(produit, nouvelleQuantite);
                panierDAO.update(panier);
            } else {
                throw new IllegalArgumentException("Stock insuffisant pour le produit: " + produit.getNom());
            }
        }
    }

    /**
     * Calcule le total du panier
     */
    public Double calculerTotalPanier(Panier panier) {
        if (panier != null) {
            panier.calculerTotal();
            return panier.getTotal();
        }
        return 0.0;
    }

    /**
     * Vérifie si un produit est dans le panier
     */
    public boolean estProduitDansPanier(Panier panier, Long produitId) {
        if (panier != null && panier.getLignePaniers() != null) {
            return panier.getLignePaniers().stream()
                    .anyMatch(ligne -> ligne.getProduit().getId().equals(produitId));
        }
        return false;
    }

    /**
     * Récupère la quantité d'un produit dans le panier
     */
    public int getQuantiteProduitDansPanier(Panier panier, Long produitId) {
        if (panier != null && panier.getLignePaniers() != null) {
            return panier.getLignePaniers().stream()
                    .filter(ligne -> ligne.getProduit().getId().equals(produitId))
                    .findFirst()
                    .map(ligne -> ligne.getQuantite())
                    .orElse(0);
        }
        return 0;
    }
}