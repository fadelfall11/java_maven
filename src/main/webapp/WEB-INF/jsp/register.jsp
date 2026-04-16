<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Inscription - E-Commerce</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="login-page">
  <div class="login-container">
    <div class="login-card">
      <h2>Créer un compte</h2>
      <p>Inscrivez-vous pour accéder à l'application</p>

      <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
      <% } %>

      <form method="post" action="${pageContext.request.contextPath}/register">
        <div class="form-group">
          <label for="email">Email</label>
          <input type="email" id="email" name="email" required placeholder="votre@email.com">
        </div>
        <div class="form-group">
          <label for="password">Mot de passe</label>
          <input type="password" id="password" name="password" required placeholder="••••••••">
        </div>
        <div class="form-group">
          <label for="confirmPassword">Confirmer mot de passe</label>
          <input type="password" id="confirmPassword" name="confirmPassword" required placeholder="••••••••">
        </div>
        <button type="submit" class="btn-login">S'inscrire</button>
      </form>

      <div style="margin-top: 16px; text-align: center;">
        <a href="${pageContext.request.contextPath}/login" style="color: #667eea; text-decoration: none; font-weight: 500;">Déjà un compte ? Se connecter</a>
      </div>
    </div>
  </div>
</body>
</html>
