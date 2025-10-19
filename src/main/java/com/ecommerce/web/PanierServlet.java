package com.ecommerce.web;

import com.ecommerce.entity.Panier;
import com.ecommerce.service.PanierService;
import com.ecommerce.service.ProduitService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "PanierServlet", urlPatterns = {"/panier"})
public class PanierServlet extends HttpServlet {

    private PanierService panierService;
    private ProduitService produitService;

    @Override
    public void init() throws ServletException {
        this.panierService = new PanierService();
        this.produitService = new ProduitService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "view";
        }

        switch (action) {
            case "view":
                viewPanier(request, response);
                break;
            default:
                viewPanier(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action manquante");
            return;
        }

        switch (action) {
            case "add":
                ajouterAuPanier(request, response);
                break;
            case "remove":
                supprimerDuPanier(request, response);
                break;
            case "clear":
                viderPanier(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action non supportée");
                break;
        }
    }

    private void viewPanier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Panier panier = (Panier) session.getAttribute("panier");

        if (panier == null) {
            panier = new Panier();
            session.setAttribute("panier", panier);
        }

        request.setAttribute("panier", panier);
        request.getRequestDispatcher("/WEB-INF/views/panier/view.jsp").forward(request, response);
    }

    private void ajouterAuPanier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String produitIdParam = request.getParameter("produitId");
        String quantiteParam = request.getParameter("quantite");

        if (produitIdParam != null && quantiteParam != null) {
            try {
                Long produitId = Long.parseLong(produitIdParam);
                int quantite = Integer.parseInt(quantiteParam);

                HttpSession session = request.getSession();
                Panier panier = (Panier) session.getAttribute("panier");

                if (panier == null) {
                    panier = new Panier();
                    session.setAttribute("panier", panier);
                }

                panier.ajouterProduit(produitService.getProduitById(produitId), quantite);
                response.sendRedirect(request.getContextPath() + "/panier?action=view");

            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Paramètres invalides");
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Paramètres manquants");
        }
    }

    private void supprimerDuPanier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String produitIdParam = request.getParameter("produitId");

        if (produitIdParam != null) {
            try {
                Long produitId = Long.parseLong(produitIdParam);

                HttpSession session = request.getSession();
                Panier panier = (Panier) session.getAttribute("panier");

                if (panier != null) {
                    panier.supprimerProduit(produitId);
                }

                response.sendRedirect(request.getContextPath() + "/panier?action=view");

            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de produit invalide");
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de produit manquant");
        }
    }

    private void viderPanier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Panier panier = (Panier) session.getAttribute("panier");

        if (panier != null) {
            panier.viderPanier();
        }

        response.sendRedirect(request.getContextPath() + "/panier?action=view");
    }
}