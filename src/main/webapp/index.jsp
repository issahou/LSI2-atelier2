<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Accueil - Ecommerce</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <div class="jumbotron">
        <h1 class="display-4">Bienvenue sur notre site Ecommerce</h1>
        <p class="lead">Découvrez nos produits et faites vos achats en ligne.</p>
        <hr class="my-4">
        <p>Application développée avec JPA, Servlets MVC2 et WildFly.</p>
        <a class="btn btn-primary btn-lg" href="${pageContext.request.contextPath}/produits">
            Voir les produits
        </a>
        <a class="btn btn-outline-secondary btn-lg" href="${pageContext.request.contextPath}/panier">
            Mon panier
        </a>
    </div>

    <div class="row mt-5">
        <div class="col-md-4">
            <h3>🛒 Gestion Panier</h3>
            <p>Ajoutez, modifiez et gérez vos articles facilement.</p>
        </div>
        <div class="col-md-4">
            <h3>📦 Catalogue Produits</h3>
            <p>Parcourez notre large sélection de produits.</p>
        </div>
        <div class="col-md-4">
            <h3>⚙️ Technologies</h3>
            <p>JPA, MVC2, CDI, WildFly, MySQL</p>
        </div>
    </div>
</div>
</body>
</html>