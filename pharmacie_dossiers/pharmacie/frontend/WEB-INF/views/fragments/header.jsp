<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Pharmacie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<c:if test="${not empty sessionScope.utilisateur}">
    <nav>
        <a href="${pageContext.request.contextPath}/app/dashboard">Accueil</a>
        <a href="${pageContext.request.contextPath}/app/medicaments">Médicaments</a>
        <form method="post" action="${pageContext.request.contextPath}/logout">
            <button>Déconnexion</button>
        </form>
    </nav>
</c:if>
<main>
