package com.ecommerce.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
    private static final String PERSISTENCE_UNIT_NAME = "ecommercePU";
    private static EntityManagerFactory factory;

    public static EntityManagerFactory getEntityManagerFactory() {
        if (factory == null) {
            try {
                factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
                System.out.println("✅ EntityManagerFactory créé avec succès");
            } catch (Exception e) {
                System.err.println("❌ Erreur création EntityManagerFactory: " + e.getMessage());
                e.printStackTrace();
                throw new RuntimeException("Impossible de créer EntityManagerFactory", e);
            }
        }
        return factory;
    }

    public static EntityManager getEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
            System.out.println("🔴 EntityManagerFactory fermé");
        }
    }
}