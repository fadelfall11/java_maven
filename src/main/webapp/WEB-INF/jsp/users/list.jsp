<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Utilisateurs - E-Commerce</title>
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
    <h1 class="page-title">Utilisateurs</h1>
    <p>
      <a href="${pageContext.request.contextPath}/users/add" class="btn btn-primary">Nouvel utilisateur</a>
    </p>
    <div class="table-wrapper">
      <table>
        <thead>
          <tr>
            <th>Id</th>
            <th>Email</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach items="${users}" var="u">
            <tr>
              <td>${u.id}</td>
              <td>${u.email}</td>
              <td>
                <a href="${pageContext.request.contextPath}/users/edit?id=${u.id}" class="btn btn-secondary btn-sm">Modifier</a>
                <a href="${pageContext.request.contextPath}/users/delete?id=${u.id}" class="btn btn-danger btn-sm" onclick="return confirm('Supprimer ?');">Supprimer</a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </main>
</body>
</html>
