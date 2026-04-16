<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Accueil - E-Commerce</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="home-page">

<%
  String error = request.getParameter("error");
  String registered = request.getParameter("registered");
  String msg = null;
  if ("1".equals(registered)) {
    msg = "Inscription réussie. Vous pouvez maintenant vous connecter.";
  } else if ("exists".equals(error)) {
    msg = "Cet email existe déjà.";
  } else if ("confirm".equals(error)) {
    msg = "Les mots de passe ne correspondent pas.";
  } else if ("register".equals(error)) {
    msg = "Veuillez remplir correctement le formulaire d'inscription.";
  }
%>

  <div class="auth-container">
    <div class="auth-header">
      <h2>E-Commerce</h2>
      <p>Inscription et connexion</p>
    </div>

    <% if (msg != null) { %>
      <div class="alert <%= ("1".equals(registered)) ? "alert-success" : "" %>"><%= msg %></div>
    <% } %>

    <div class="auth-grid">
      <div class="auth-card">
        <h3>Connexion</h3>
        <form method="post" action="${pageContext.request.contextPath}/login">
          <div class="form-group">
            <label for="loginEmail">Email</label>
            <input type="email" id="loginEmail" name="email" required placeholder="votre@email.com">
          </div>
          <div class="form-group">
            <label for="loginPassword">Mot de passe</label>
            <input type="password" id="loginPassword" name="password" required placeholder="••••••••">
          </div>
          <button type="submit" class="btn-login">Se connecter</button>
        </form>
      </div>

      <div class="auth-card">
        <h3>Inscription</h3>
        <form method="post" action="${pageContext.request.contextPath}/register">
          <div class="form-group">
            <label for="registerEmail">Email</label>
            <input type="email" id="registerEmail" name="email" required placeholder="votre@email.com">
          </div>
          <div class="form-group">
            <label for="registerPassword">Mot de passe</label>
            <input type="password" id="registerPassword" name="password" required placeholder="••••••••">
          </div>
          <div class="form-group">
            <label for="registerConfirmPassword">Confirmer mot de passe</label>
            <input type="password" id="registerConfirmPassword" name="confirmPassword" required placeholder="••••••••">
          </div>
          <button type="submit" class="btn-login">S'inscrire</button>
        </form>
      </div>
    </div>
  </div>
</body>
</html>
