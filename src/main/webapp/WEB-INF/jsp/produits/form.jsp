<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>${empty produit.id ? 'Ajout' : 'Modification'} produit - E-Commerce</title>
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
    <h1 class="page-title">${empty produit.id ? 'Nouveau produit' : 'Modifier produit'}</h1>
    <div class="form-card">
      <form method="post" action="${pageContext.request.contextPath}/produits">
        <c:if test="${not empty produit.id}">
          <input type="hidden" name="id" value="${produit.id}">
        </c:if>
        <div class="form-group">
          <label for="ref">Référence</label>
          <input type="text" id="ref" name="ref" value="${produit.ref}" required>
        </div>
        <div class="form-group">
          <label for="name">Nom</label>
          <input type="text" id="name" name="name" value="${produit.name}" required>
        </div>
        <div class="form-group">
          <label for="stock">Stock</label>
          <input type="number" id="stock" name="stock" value="${produit.stock}" step="any" required>
        </div>
        <div class="form-group">
          <label for="userId">Utilisateur</label>
          <select id="userId" name="userId" required>
            <option value="">-- Choisir --</option>
            <c:forEach items="${users}" var="u">
              <option value="${u.id}" ${produit.userId == u.id ? 'selected' : ''}>${u.email}</option>
            </c:forEach>
          </select>
        </div>
        <div class="form-actions">
          <button type="submit" class="btn btn-primary">Enregistrer</button>
          <a href="${pageContext.request.contextPath}/produits" class="btn btn-secondary">Annuler</a>
        </div>
      </form>
    </div>
  </main>
</body>
</html>
