<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="fragments/header.jsp" %>
<h1>Médicaments</h1>
<form method="get">
    <input name="nom" placeholder="Nom" value="<c:out value='${param.nom}'/>">
    <button>Rechercher</button>
</form>
<table>
    <tr><th>Nom</th><th>Dosage</th><th>Prix</th><th>Stock</th><th>Expiration</th></tr>
    <c:forEach var="m" items="${medicaments}">
        <tr>
            <td><c:out value="${m.nom}"/></td>
            <td><c:out value="${m.dosage}"/></td>
            <td>${m.prixUnitaire}</td>
            <td>${m.stockActuel}</td>
            <td>${m.dateExpiration}</td>
        </tr>
    </c:forEach>
</table>
<%@ include file="fragments/footer.jsp" %>
