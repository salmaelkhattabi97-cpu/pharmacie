<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="fragments/header.jsp" %>

<div class="page-container">

    <h1>
        <c:choose>
            <c:when test="${sessionScope.utilisateur.role == 'ADMIN'}">
                Suivi des ventes
            </c:when>
            <c:otherwise>
                Espace vendeur - Nouvelle vente
            </c:otherwise>
        </c:choose>
    </h1>

    <c:if test="${param.success == '1'}">
        <p class="success">Vente enregistrée avec succès !</p>
    </c:if>

    <c:if test="${not empty erreur}">
        <p class="erreur"><c:out value="${erreur}"/></p>
    </c:if>

    <c:if test="${sessionScope.utilisateur.role == 'VENDEUR'}">
        <section class="vente-section">
            <h2>Créer une vente</h2>
            <p>Saisissez les quantités souhaitées. Laissez 0 si vous ne voulez pas ajouter un médicament.</p>

            <form method="post"
                  action="${pageContext.request.contextPath}/app/ventes">

                <table>
                    <thead>
                        <tr>
                            <th>Médicament</th>
                            <th>Dosage</th>
                            <th>Prix unitaire</th>
                            <th>Stock disponible</th>
                            <th>Quantité à vendre</th>
                        </tr>
                    </thead>

                    <tbody>
                        <c:forEach var="m" items="${medicaments}">
                            <tr>
                                <td><c:out value="${m.nom}"/></td>
                                <td><c:out value="${m.dosage}"/></td>
                                <td>${m.prixUnitaire} DH</td>
                                <td>${m.stockActuel}</td>
                                <td>
                                    <input type="number"
                                           name="qte_${m.id}"
                                           min="0"
                                           max="${m.stockActuel}"
                                           value="0"
                                           <c:if test="${m.stockActuel == 0}">disabled</c:if>>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>

                <button type="submit">Enregistrer la vente</button>
            </form>
        </section>
    </c:if>

    <section class="vente-section">
        <h2>
            <c:choose>
                <c:when test="${sessionScope.utilisateur.role == 'ADMIN'}">
                    Toutes les ventes
                </c:when>
                <c:otherwise>
                    Mes ventes
                </c:otherwise>
            </c:choose>
        </h2>

        <table>
            <thead>
                <tr>
                    <th>Numéro</th>
                    <th>Date</th>
                    <th>Montant total</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="v" items="${ventes}">
                    <tr>
                        <td>${v.id}</td>
                        <td>${v.dateVente}</td>
                        <td>${v.montantTotal} DH</td>
                    </tr>
                </c:forEach>

                <c:if test="${empty ventes}">
                    <tr>
                        <td colspan="3">Aucune vente enregistrée.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </section>

</div>

<%@ include file="fragments/footer.jsp" %>