<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Login – BarberSys</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        body { display:flex; align-items:center; justify-content:center; min-height:100vh; background:#f4f5f7; }
        .login-box { background:#fff; border:1px solid #e8e8e8; border-radius:12px; padding:36px 32px; width:100%; max-width:380px; }
        .login-logo { text-align:center; margin-bottom:24px; }
        .login-logo h1 { font-size:22px; font-weight:700; color:#1e1e1e; }
        .login-logo p  { font-size:13px; color:#999; margin-top:4px; }
        .divider { text-align:center; color:#ccc; font-size:12px; margin:16px 0; }
        .register-link { text-align:center; margin-top:16px; font-size:13px; color:#666; }
        .register-link a { color:#2e7d32; font-weight:500; text-decoration:none; }
    </style>
</head>
<body>
<div class="login-box">
    <div class="login-logo">
        <h1>✂ BarberSys</h1>
        <p>Sistema de gestión de peluquería</p>
    </div>

    <c:if test="${param.msg == 'registro'}">
        <div class="alert alert-success">✓ Cuenta creada. Inicia sesión.</div>
    </c:if>
    <c:if test="${param.msg == 'logout'}">
        <div class="alert alert-info">Sesión cerrada correctamente.</div>
    </c:if>
    <c:if test="${param.error == 'acceso'}">
        <div class="alert alert-danger">No tienes permiso para acceder a esa sección.</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">⚠ ${error}</div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/login">
        <div class="form-group">
            <label for="username">Usuario</label>
            <input type="text" id="username" name="username" class="form-control"
                   placeholder="Tu nombre de usuario" required autofocus>
        </div>
        <div class="form-group">
            <label for="password">Contraseña</label>
            <input type="password" id="password" name="password" class="form-control"
                   placeholder="Tu contraseña" required>
        </div>
        <button type="submit" class="btn btn-primary" style="width:100%;justify-content:center;margin-top:8px">
            Iniciar sesión
        </button>
    </form>

    <div class="divider">¿No tienes cuenta?</div>
    <div class="register-link">
        <a href="${pageContext.request.contextPath}/registro">Regístrate como cliente</a>
    </div>
</div>
</body>
</html>
