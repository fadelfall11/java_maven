<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Produits - E-Commerce</title>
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
    <h1 class="page-title">Produits</h1>
    <p>
      <a href="${pageContext.request.contextPath}/produits/add" class="btn btn-primary">Nouveau produit</a>
    </p>
    <div class="table-wrapper">
      <table>
        <thead>
          <tr>
            <th>Id</th>
            <th>Réf</th>
            <th>Nom</th>
            <th>Stock</th>
            <th>Utilisateur</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach items="${produits}" var="p">
            <tr>
              <td>${p.id}</td>
              <td>${p.ref}</td>
              <td>${p.name}</td>
              <td>${p.stock}</td>
              <td>${p.userEmail}</td>
              <td>
                <a href="${pageContext.request.contextPath}/produits/edit?id=${p.id}" class="btn btn-secondary btn-sm">Modifier</a>
                <a href="${pageContext.request.contextPath}/produits/delete?id=${p.id}" class="btn btn-danger btn-sm" onclick="return confirm('Supprimer ?');">Supprimer</a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </main>
</body>
</html>
