package com.ecommerce.dao;

import com.ecommerce.entity.Panier;
import com.ecommerce.entity.Internaute;
import jakarta.persistence.*;
import java.util.List;


public class PanierDAO extends GenericDAO<Panier> {

    public PanierDAO() {
        super(Panier.class);
    }

    public Panier findByInternaute(Long internauteId) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Panier> query = em.createQuery(
                    "SELECT p FROM Panier p WHERE p.internaute.id = :internauteId", Panier.class);
            query.setParameter("internauteId", internauteId);
            List<Panier> result = query.getResultList();
            return result.isEmpty() ? null : result.get(0);
        } finally {
            em.close();
        }
    }
}