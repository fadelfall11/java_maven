<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Tableau de bord - E-Commerce</title>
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
    <div class="user-info">
      <c:if test="${sessionScope.user != null}">
        ${sessionScope.user.email} | <a href="${pageContext.request.contextPath}/logout">Déconnexion</a>
      </c:if>
    </div>
  </nav>
  <main class="container">
    <h1 class="page-title">Tableau de bord</h1>
    <div class="dashboard-links">
      <a href="${pageContext.request.contextPath}/users">
        <h3>Utilisateurs</h3>
        <p>Gérer les utilisateurs</p>
      </a>
      <a href="${pageContext.request.contextPath}/produits">
        <h3>Produits</h3>
        <p>Gérer le catalogue produits</p>
      </a>
      <a href="${pageContext.request.contextPath}/achats">
        <h3>Achats</h3>
        <p>Gérer les achats</p>
      </a>
      <a href="${pageContext.request.contextPath}/ventes">
        <h3>Ventes</h3>
        <p>Gérer les ventes</p>
      </a>
    </div>
  </main>
</body>
</html>
