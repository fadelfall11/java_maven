<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Ventes - E-Commerce</title>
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
    <h1 class="page-title">Ventes</h1>
    <p>
      <a href="${pageContext.request.contextPath}/ventes/add" class="btn btn-primary">Nouvelle vente</a>
    </p>
    <div class="table-wrapper">
      <table>
        <thead>
          <tr>
            <th>Id</th>
            <th>Date</th>
            <th>Quantité</th>
            <th>Produit</th>
            <th>Utilisateur</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach items="${ventes}" var="v">
            <tr>
              <td>${v.id}</td>
              <td><fmt:formatDate value="${v.dateP}" pattern="dd/MM/yyyy"/></td>
              <td>${v.quantity}</td>
              <td>${v.productRef}</td>
              <td>${v.userEmail}</td>
              <td>
                <a href="${pageContext.request.contextPath}/ventes/edit?id=${v.id}" class="btn btn-secondary btn-sm">Modifier</a>
                <a href="${pageContext.request.contextPath}/ventes/delete?id=${v.id}" class="btn btn-danger btn-sm" onclick="return confirm('Supprimer ?');">Supprimer</a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </main>
</body>
</html>
