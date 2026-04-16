<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Connexion - E-Commerce</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="login-page">
  <div class="login-container">
    <div class="login-card">
      <h2>Bienvenue</h2>
      <p>Connectez-vous à votre espace</p>
      <% if ("1".equals(request.getParameter("registered"))) { %>
        <div class="alert alert-success">Inscription réussie. Vous pouvez maintenant vous connecter.</div>
      <% } %>
      <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
      <% } %>
      <form method="post" action="${pageContext.request.contextPath}/login">
        <div class="form-group">
          <label for="email">Email</label>
          <input type="email" id="email" name="email" required placeholder="votre@email.com">
        </div>
        <div class="form-group">
          <label for="password">Mot de passe</label>
          <input type="password" id="password" name="password" required placeholder="••••••••">
        </div>
        <button type="submit" class="btn-login">Se connecter</button>
      </form>
      <div style="margin-top: 16px; text-align: center;">
        <a href="${pageContext.request.contextPath}/register" style="color: #667eea; text-decoration: none; font-weight: 500;">Créer un compte</a>
      </div>
    </div>
  </div>
</body>
</html>
