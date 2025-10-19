package com.ecommerce.util;

import com.ecommerce.entity.Categorie;
import com.ecommerce.entity.Produit;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class DataInitializer {

    private static boolean initialized = false;

    public static void initialize() {
        if (initialized) {
            return;
        }

        EntityManager em = null;
        EntityTransaction transaction = null;

        try {
            em = JPAUtil.getEntityManager();
            transaction = em.getTransaction();
            transaction.begin();

            // Vérifier si les catégories existent déjà
            List<Categorie> categories = em.createQuery("SELECT c FROM Categorie c", Categorie.class).getResultList();

            if (categories.isEmpty()) {
                System.out.println("🚀 Initialisation des données...");

                // Création des catégories
                Categorie electronique = new Categorie("Électronique", "Produits électroniques et high-tech");
                Categorie vetements = new Categorie("Vêtements", "Vêtements pour hommes, femmes et enfants");
                Categorie livres = new Categorie("Livres", "Livres de tous genres");
                Categorie sport = new Categorie("Sport", "Équipements sportifs");
                Categorie maison = new Categorie("Maison", "Articles pour la maison");

                em.persist(electronique);
                em.persist(vetements);
                em.persist(livres);
                em.persist(sport);
                em.persist(maison);

                // Flush pour obtenir les IDs
                em.flush();

                // Création des produits
                Produit p1 = new Produit("Smartphone Samsung Galaxy", "Smartphone Android 128GB, 6.7 pouces", 699.99, 50, electronique);
                Produit p2 = new Produit("Laptop HP Pavilion", "Ordinateur portable 15 pouces, 16GB RAM, 512GB SSD", 899.99, 30, electronique);
                Produit p3 = new Produit("T-shirt Cotton Homme", "T-shirt 100% cotton, taille M", 19.99, 100, vetements);
                Produit p4 = new Produit("Jean Slim Fit", "Jean délavé slim fit, taille 32", 49.99, 75, vetements);
                Produit p5 = new Produit("Roman Policier - Meurtre à Paris", "Best-seller du mois, 320 pages", 14.99, 200, livres);
                Produit p6 = new Produit("Livre de Cuisine", "Recettes traditionnelles françaises", 29.99, 50, livres);
                Produit p7 = new Produit("Ballon de Football", "Ballon officiel taille 5", 24.99, 40, sport);
                Produit p8 = new Produit("Raquette de Tennis", "Raquette professionnelle en graphite", 89.99, 20, sport);
                Produit p9 = new Produit("Cafetière Italienne", "Cafetière 6 tasses en acier inoxydable", 34.99, 60, maison);
                Produit p10 = new Produit("Set de Casseroles", "Set de 5 casseroles anti-adhésives", 129.99, 25, maison);

                em.persist(p1);
                em.persist(p2);
                em.persist(p3);
                em.persist(p4);
                em.persist(p5);
                em.persist(p6);
                em.persist(p7);
                em.persist(p8);
                em.persist(p9);
                em.persist(p10);

                transaction.commit();
                System.out.println("✅ Données initialisées avec succès!");
            } else {
                System.out.println("✅ Données déjà présentes dans la base");
                transaction.rollback();
            }

            initialized = true;

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("❌ Erreur lors de l'initialisation des données: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    public static void main(String[] args) {
        initialize();
        JPAUtil.shutdown();
    }
}