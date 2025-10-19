package com.ecommerce.dao;

import jakarta.persistence.*;
import com.ecommerce.entity.Produit;

import java.util.List;


public class ProduitDAO extends GenericDAO<Produit> {

    public ProduitDAO() {
        super(Produit.class);
    }

    public List<Produit> findByCategorie(Long categorieId) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Produit> query = em.createQuery(
                    "SELECT p FROM Produit p WHERE p.categorie.id = :categorieId", Produit.class);
            query.setParameter("categorieId", categorieId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Produit> searchByName(String nom) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Produit> query = em.createQuery(
                    "SELECT p FROM Produit p WHERE LOWER(p.nom) LIKE LOWER(:nom)", Produit.class);
            query.setParameter("nom", "%" + nom + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}