<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Pharmacie - Gestion</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<c:if test="${not empty sessionScope.utilisateur}">
    <nav>
        <a href="${pageContext.request.contextPath}/app/dashboard">
            Accueil
        </a>

        <c:choose>
            <c:when test="${sessionScope.utilisateur.role == 'ADMIN'}">
                <a href="${pageContext.request.contextPath}/app/medicaments">
                    Médicaments
                </a>

                <a href="${pageContext.request.contextPath}/app/ventes">
                    Toutes les ventes
                </a>
            </c:when>

            <c:when test="${sessionScope.utilisateur.role == 'VENDEUR'}">
                <a href="${pageContext.request.contextPath}/app/medicaments">
                    Consulter le stock
                </a>

                <a href="${pageContext.request.contextPath}/app/ventes">
                    Nouvelle vente
                </a>
            </c:when>
        </c:choose>

        <form method="post"
              action="${pageContext.request.contextPath}/logout">
            <button type="submit">Déconnexion</button>
        </form>
    </nav>
</c:if>

<main>