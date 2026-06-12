<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Registro – BarberSys</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <style>
    body { display:flex; align-items:center; justify-content:center; min-height:100vh; background:#f4f5f7; }
    .registro-box { background:#fff; border:1px solid #e8e8e8; border-radius:12px; padding:36px 32px; width:100%; max-width:440px; }
    .registro-logo { text-align:center; margin-bottom:24px; }
    .registro-logo h1 { font-size:22px; font-weight:700; color:#1e1e1e; }
    .registro-logo p  { font-size:13px; color:#999; margin-top:4px; }
    .login-link { text-align:center; margin-top:16px; font-size:13px; color:#666; }
    .login-link a { color:#2e7d32; font-weight:500; text-decoration:none; }
  </style>
</head>
<body>
<div class="registro-box">
  <div class="registro-logo">
    <h1>✂ BarberSys</h1>
    <p>Crear cuenta de cliente</p>
  </div>

  <c:if test="${not empty error}">
    <div class="alert alert-danger">⚠ ${error}</div>
  </c:if>

  <form method="post" action="${pageContext.request.contextPath}/registro">

    <div class="form-group">
      <label for="nombre">Nombre completo *</label>
      <input type="text" id="nombre" name="nombre" class="form-control"
             placeholder="Tu nombre completo" required>
    </div>

    <div class="form-row">
      <div class="form-group">
        <label for="telefono">Teléfono</label>
        <input type="text" id="telefono" name="telefono" class="form-control"
               placeholder="310 234 5678">
      </div>
      <div class="form-group">
        <label for="email">Email</label>
        <input type="email" id="email" name="email" class="form-control"
               placeholder="correo@ejemplo.com">
      </div>
    </div>

    <div class="form-group">
      <label for="username">Nombre de usuario *</label>
      <input type="text" id="username" name="username" class="form-control"
             placeholder="Sin espacios, ej: juan123" required>
    </div>

    <div class="form-row">
      <div class="form-group">
        <label for="password">Contraseña *</label>
        <input type="password" id="password" name="password" class="form-control"
               placeholder="Mínimo 4 caracteres" required>
      </div>
      <div class="form-group">
        <label for="confirmar">Confirmar *</label>
        <input type="password" id="confirmar" name="confirmar" class="form-control"
               placeholder="Repite la contraseña" required>
      </div>
    </div>

    <button type="submit" class="btn btn-primary" style="width:100%;justify-content:center;margin-top:8px">
      Crear cuenta
    </button>
  </form>

  <div class="login-link">
    ¿Ya tienes cuenta? <a href="${pageContext.request.contextPath}/login">Inicia sesión</a>
  </div>
</div>
</body>
</html>
