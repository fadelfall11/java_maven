<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>${empty user.id ? 'Ajout' : 'Modification'} utilisateur - E-Commerce</title>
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
    <h1 class="page-title">${empty user.id ? 'Nouvel utilisateur' : 'Modifier utilisateur'}</h1>
    <div class="form-card">
      <form method="post" action="${pageContext.request.contextPath}/users">
        <c:if test="${not empty user.id}">
          <input type="hidden" name="id" value="${user.id}">
        </c:if>
        <div class="form-group">
          <label for="email">Email</label>
          <input type="email" id="email" name="email" value="${user.email}" required>
        </div>
        <div class="form-group">
          <label for="password">Mot de passe</label>
          <input type="password" id="password" name="password" value="${user.password}" ${empty user.id ? 'required' : ''} placeholder="${empty user.id ? '' : 'Laisser vide pour ne pas changer'}">
        </div>
        <div class="form-actions">
          <button type="submit" class="btn btn-primary">Enregistrer</button>
          <a href="${pageContext.request.contextPath}/users" class="btn btn-secondary">Annuler</a>
        </div>
      </form>
    </div>
  </main>
</body>
</html>
