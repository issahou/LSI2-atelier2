<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.ecommerce.entity.Produit" %>
<%@ page import="java.util.List" %>
<%
    List<Produit> produits = (List<Produit>) request.getAttribute("produits");
    String searchTerm = (String) request.getAttribute("searchTerm");
    if (searchTerm == null) {
        searchTerm = request.getParameter("searchTerm");
    }
    boolean produitsVides = produits == null || produits.isEmpty();
%>
<!DOCTYPE html>
<html>
<head>
    <title>Vitrine des Produits</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</head>
<body>
<div class="container mt-4">
    <h1>Vitrine des Produits</h1>

    <!-- Barre de recherche -->
    <form action="${pageContext.request.contextPath}/produits" method="post" class="mb-4">
        <input type="hidden" name="action" value="search">
        <div class="input-group">
            <input type="text" name="searchTerm" class="form-control"
                   placeholder="Rechercher un produit..." value="<%= searchTerm != null ? searchTerm : "" %>">
            <button type="submit" class="btn btn-primary">Rechercher</button>
        </div>
    </form>

    <!-- Liste des produits -->
    <div class="row">
        <% if (!produitsVides) {
            for (Produit produit : produits) {
        %>
        <div class="col-md-4 mb-4">
            <div class="card h-100">
                <div class="card-body">
                    <h5 class="card-title"><%= produit.getNom() %></h5>
                    <p class="card-text"><%= produit.getDescription() != null ? produit.getDescription() : "" %></p>
                    <p class="card-text">
                        <strong>Prix: <%= String.format("%.2f €", produit.getPrix()) %></strong>
                    </p>
                    <p class="card-text">
                        Stock: <%= produit.getStock() != null ? produit.getStock() : 0 %> unités
                    </p>
                </div>
                <div class="card-footer">
                    <a href="${pageContext.request.contextPath}/produits?action=view&id=<%= produit.getId() %>"
                       class="btn btn-info btn-sm">Voir détails</a>
                    <form action="${pageContext.request.contextPath}/panier" method="post"
                          class="d-inline" onsubmit="return validateQuantity(this, <%= produit.getStock() != null ? produit.getStock() : 0 %>)">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="produitId" value="<%= produit.getId() %>">
                        <input type="number" name="quantite" value="1" min="1" max="<%= produit.getStock() != null ? produit.getStock() : 0 %>"
                               class="form-control form-control-sm d-inline-block" style="width: 80px;">
                        <button type="submit" class="btn btn-success btn-sm">Ajouter au panier</button>
                    </form>
                </div>
            </div>
        </div>
        <% }
        } %>
    </div>

    <% if (produitsVides) { %>
    <div class="alert alert-info">
        Aucun produit trouvé.
    </div>
    <% } %>
</div>

<script>
    function validateQuantity(form, maxStock) {
        const quantite = parseInt(form.quantite.value);

        if (quantite < 1) {
            alert('La quantité doit être au moins 1');
            return false;
        }

        if (quantite > maxStock) {
            alert('Quantité demandée dépasse le stock disponible');
            return false;
        }

        return true;
    }

    // Animation d'ajout au panier avec jQuery
    $(document).ready(function() {
        $('form').on('submit', function(e) {
            if ($(this).attr('action').includes('panier')) {
                const button = $(this).find('button[type="submit"]');
                button.html('<span class="spinner-border spinner-border-sm" role="status" aria-hidden="true"></span> Ajout...');
                button.prop('disabled', true);
            }
        });
    });
</script>
</body>
</html>