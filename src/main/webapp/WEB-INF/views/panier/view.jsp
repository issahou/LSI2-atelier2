<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.ecommerce.entity.Panier" %>
<%@ page import="com.ecommerce.entity.LignePanier" %>
<%@ page import="java.util.List" %>
<%
    Panier panier = (Panier) session.getAttribute("panier");
    boolean panierVide = panier == null || panier.getLignePaniers().isEmpty();
    List<LignePanier> lignes = panier != null ? panier.getLignePaniers() : null;
%>
<!DOCTYPE html>
<html>
<head>
    <title>Mon Panier</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</head>
<body>
<div class="container mt-4">
    <h1>Mon Panier</h1>

    <% if (!panierVide) { %>
    <div class="table-responsive">
        <table class="table table-striped">
            <thead>
            <tr>
                <th>Produit</th>
                <th>Prix unitaire</th>
                <th>Quantité</th>
                <th>Sous-total</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <% for (LignePanier ligne : lignes) { %>
            <tr>
                <td><%= ligne.getProduit().getNom() %></td>
                <td><%= String.format("%.2f €", ligne.getProduit().getPrix()) %></td>
                <td><%= ligne.getQuantite() %></td>
                <td><%= String.format("%.2f €", ligne.getSousTotal()) %></td>
                <td>
                    <form action="${pageContext.request.contextPath}/panier" method="post"
                          class="d-inline">
                        <input type="hidden" name="action" value="remove">
                        <input type="hidden" name="produitId" value="<%= ligne.getProduit().getId() %>">
                        <button type="submit" class="btn btn-danger btn-sm">Supprimer</button>
                    </form>
                </td>
            </tr>
            <% } %>
            </tbody>
            <tfoot>
            <tr>
                <td colspan="3" class="text-end"><strong>Total:</strong></td>
                <td colspan="2"><strong><%= String.format("%.2f €", panier.getTotal()) %></strong></td>
            </tr>
            </tfoot>
        </table>
    </div>

    <div class="d-flex justify-content-between">
        <form action="${pageContext.request.contextPath}/panier" method="post">
            <input type="hidden" name="action" value="clear">
            <button type="submit" class="btn btn-warning">Vider le panier</button>
        </form>

        <a href="${pageContext.request.contextPath}/produits" class="btn btn-secondary">
            Continuer les achats
        </a>

        <button class="btn btn-success" onclick="passerCommande()">
            Passer la commande
        </button>
    </div>
    <% } else { %>
    <div class="alert alert-info">
        Votre panier est vide.
    </div>
    <a href="${pageContext.request.contextPath}/produits" class="btn btn-primary">
        Découvrir nos produits
    </a>
    <% } %>
</div>

<script>
    function passerCommande() {
        if (confirm('Voulez-vous passer commande pour ces articles?')) {
            alert('Commande passée avec succès!');
            window.location.href = '${pageContext.request.contextPath}/commande?action=confirm';
        }
    }

    $(document).ready(function() {
        $('form').on('submit', function(e) {
            if ($(this).find('input[name="action"]').val() === 'remove') {
                e.preventDefault();
                const form = this;

                if (confirm('Êtes-vous sûr de vouloir supprimer ce produit du panier?')) {
                    $(form).find('button').html('Suppression...').prop('disabled', true);
                    form.submit();
                }
            }
        });
    });
</script>
</body>
</html>