<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="fragments/header.jsp" %>

<div class="page-container">

    <c:choose>
        <c:when test="${sessionScope.utilisateur.role == 'ADMIN'}">

            <h1>Administration - Pharmacie</h1>
            <h2>Bienvenue, <c:out value="${sessionScope.utilisateur.nom}"/></h2>

            <section class="dashboard">
                <div class="card">
                    <h3>Médicaments</h3>
                    <p>${dashboard.nbMedicaments}</p>
                </div>

                <div class="card">
                    <h3>Médicaments périmés</h3>
                    <p>${dashboard.nbPerimes}</p>
                </div>

                <div class="card">
                    <h3>Ventes</h3>
                    <p>${dashboard.nbVentes}</p>
                </div>

                <div class="card">
                    <h3>Chiffre d'affaires</h3>
                    <p>${dashboard.chiffreAffaires} DH</p>
                </div>
            </section>

            <h2>Gestion de la pharmacie</h2>

            <div class="dashboard">
                <div class="card">
                    <h3>Médicaments</h3>
                    <p>Consulter le stock et les médicaments.</p>
                    <a href="${pageContext.request.contextPath}/app/medicaments">
                        Consulter
                    </a>
                </div>

                <div class="card">
                    <h3>Ventes</h3>
                    <p>Suivre toutes les ventes de la pharmacie.</p>
                    <a href="${pageContext.request.contextPath}/app/ventes">
                        Suivre les ventes
                    </a>
                </div>
            </div>

        </c:when>

        <c:when test="${sessionScope.utilisateur.role == 'VENDEUR'}">

            <h1>Espace Vendeur</h1>
            <h2>Bienvenue, <c:out value="${sessionScope.utilisateur.nom}"/></h2>

            <p>Bienvenue dans votre espace de travail.</p>

            <section class="dashboard">
                <div class="card">
                    <h3>Stock des médicaments</h3>
                    <p>Consulter les médicaments disponibles.</p>
                    <a href="${pageContext.request.contextPath}/app/medicaments">
                        Consulter le stock
                    </a>
                </div>

                <div class="card">
                    <h3>Nouvelle vente</h3>
                    <p>Enregistrer une vente et consulter vos ventes.</p>
                    <a href="${pageContext.request.contextPath}/app/ventes">
                        Accéder aux ventes
                    </a>
                </div>
            </section>

        </c:when>
    </c:choose>

</div>

<%@ include file="fragments/footer.jsp" %>