<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>${empty vente.id ? 'Ajout' : 'Modification'} vente - E-Commerce</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="app-layout">
  <nav class="navbar">
    <div>
      <a href="${pageContext.request.contextPath}/dashboard">Accueil</a>
      <a href="${pageContext.request.contextPath}/users">Utilisateurs</a>
      <a href="${pageContext.request.contextPath}/produits">Produits</a>
      <a href="${pageContext.request.contextPath}/achats">Achats</a>
      <a href="${pageContext.request.contextPath}/ventes">Ventes</a>
    </div>
    <div class="user-info">${sessionScope.user.email}</div>
  </nav>
  <main class="container">
    <h1 class="page-title">${empty vente.id ? 'Nouvelle vente' : 'Modifier vente'}</h1>
    <div class="form-card">
      <form method="post" action="${pageContext.request.contextPath}/ventes">
        <c:if test="${not empty vente.id}">
          <input type="hidden" name="id" value="${vente.id}">
        </c:if>
        <div class="form-group">
          <label for="dateP">Date</label>
          <c:choose>
            <c:when test="${not empty vente.dateP}"><input type="date" id="dateP" name="dateP" value="<fmt:formatDate value='${vente.dateP}' pattern='yyyy-MM-dd'/>" required></c:when>
            <c:otherwise><input type="date" id="dateP" name="dateP" value="" required></c:otherwise>
          </c:choose>
        </div>
        <div class="form-group">
          <label for="quantity">Quantité</label>
          <input type="number" id="quantity" name="quantity" value="${vente.quantity}" step="any" required>
        </div>
        <div class="form-group">
          <label for="productId">Produit</label>
          <select id="productId" name="productId" required>
            <option value="">-- Choisir --</option>
            <c:forEach items="${produits}" var="p">
              <option value="${p.id}" ${vente.productId == p.id ? 'selected' : ''}>${p.ref} - ${p.name}</option>
            </c:forEach>
          </select>
        </div>
        <div class="form-group">
          <label for="userId">Utilisateur</label>
          <select id="userId" name="userId" required>
            <option value="">-- Choisir --</option>
            <c:forEach items="${users}" var="u">
              <option value="${u.id}" ${vente.userId == u.id ? 'selected' : ''}>${u.email}</option>
            </c:forEach>
          </select>
        </div>
        <div class="form-actions">
          <button type="submit" class="btn btn-primary">Enregistrer</button>
          <a href="${pageContext.request.contextPath}/ventes" class="btn btn-secondary">Annuler</a>
        </div>
      </form>
    </div>
  </main>
</body>
</html>
