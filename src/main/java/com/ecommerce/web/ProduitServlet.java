package com.ecommerce.web;

import com.ecommerce.entity.Produit;
import com.ecommerce.service.ProduitService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProduitServlet", urlPatterns = {"/produits"})
public class ProduitServlet extends HttpServlet {

    private ProduitService produitService;

    @Override
    public void init() throws ServletException {
        this.produitService = new ProduitService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                listProduits(request, response);
                break;
            case "view":
                viewProduit(request, response);
                break;
            case "search":
                searchProduits(request, response);
                break;
            default:
                listProduits(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("search".equals(action)) {
            searchProduits(request, response);
        }
    }

    private void listProduits(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Produit> produits = produitService.getAllProduits();
        request.setAttribute("produits", produits);
        request.getRequestDispatcher("/WEB-INF/views/produits/list.jsp").forward(request, response);
    }

    private void viewProduit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam != null) {
            try {
                Long id = Long.parseLong(idParam);
                Produit produit = produitService.getProduitById(id);
                request.setAttribute("produit", produit);
                request.getRequestDispatcher("/WEB-INF/views/produits/view.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de produit invalide");
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de produit manquant");
        }
    }

    private void searchProduits(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String searchTerm = request.getParameter("searchTerm");
        List<Produit> produits;

        if (searchTerm != null && !searchTerm.trim().isEmpty()) {
            produits = produitService.searchProduits(searchTerm);
        } else {
            produits = produitService.getAllProduits();
        }

        request.setAttribute("produits", produits);
        request.setAttribute("searchTerm", searchTerm);
        request.getRequestDispatcher("/WEB-INF/views/produits/list.jsp").forward(request, response);
    }
}