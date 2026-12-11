<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="fragments/header.jsp" %>
<h1>Connexion</h1>
<p class="erreur"><c:out value="${erreur}"/></p>
<form method="post" action="${pageContext.request.contextPath}/login">
    <label>Email <input type="email" name="email" value="<c:out value='${param.email}'/>" required></label>
    <label>Mot de passe <input type="password" name="motDePasse" required></label>
    <button>Se connecter</button>
</form>
<%@ include file="fragments/footer.jsp" %>
