package com.ecommerce.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "panier")
public class Panier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_creation")
    private LocalDateTime dateCreation;

    private String statut;

    private Double total;

    @OneToOne
    @JoinColumn(name = "internaute_id")
    private Internaute internaute;

    @OneToMany(mappedBy = "panier", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LignePanier> lignePaniers = new ArrayList<>();

    // Constructeurs
    public Panier() {
        this.dateCreation = LocalDateTime.now();
        this.statut = "ACTIF";
        this.total = 0.0;
    }

    public Panier(Internaute internaute) {
        this();
        this.internaute = internaute;
    }

    // Méthodes métier
    public void ajouterProduit(Produit produit, int quantite) {
        LignePanier ligneExistante = lignePaniers.stream()
                .filter(lp -> lp.getProduit().getId().equals(produit.getId()))
                .findFirst()
                .orElse(null);

        if (ligneExistante != null) {
            ligneExistante.setQuantite(ligneExistante.getQuantite() + quantite);
            ligneExistante.calculerSousTotal();
        } else {
            LignePanier nouvelleLigne = new LignePanier(this, produit, quantite);
            lignePaniers.add(nouvelleLigne);
        }
        calculerTotal();
    }

    public void supprimerProduit(Long produitId) {
        lignePaniers.removeIf(lp -> lp.getProduit().getId().equals(produitId));
        calculerTotal();
    }

    public void calculerTotal() {
        this.total = lignePaniers.stream()
                .mapToDouble(LignePanier::getSousTotal)
                .sum();
    }

    public void viderPanier() {
        lignePaniers.clear();
        this.total = 0.0;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public Internaute getInternaute() { return internaute; }
    public void setInternaute(Internaute internaute) { this.internaute = internaute; }

    public List<LignePanier> getLignePaniers() { return lignePaniers; }
    public void setLignePaniers(List<LignePanier> lignePaniers) { this.lignePaniers = lignePaniers; }
}