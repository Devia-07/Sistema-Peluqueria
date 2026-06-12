<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sistema Peluquería</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="wrapper">

    <%-- Sidebar --%>
    <aside class="sidebar">
        <div class="sidebar-logo">
            <h2>✂ BarberSys</h2>
            <p>Gestión de peluquería</p>
        </div>
        <nav>
            <a href="${pageContext.request.contextPath}/" class="active">
                <span class="ico">🏠</span> Inicio
            </a>
            <a href="${pageContext.request.contextPath}/citas">
                <span class="ico">📅</span> Citas
            </a>
            <a href="${pageContext.request.contextPath}/clientes">
                <span class="ico">👤</span> Clientes
            </a>
            <a href="${pageContext.request.contextPath}/barberos">
                <span class="ico">💈</span> Barberos
            </a>
            <a href="${pageContext.request.contextPath}/servicios">
                <span class="ico">✂</span> Servicios
            </a>
        </nav>
    </aside>

    <%-- Contenido principal --%>
    <div class="main">
        <div class="topbar">
            <div>
                <h1>Panel de control</h1>
                <p>Bienvenido al sistema de gestión de peluquería</p>
            </div>
        </div>

        <div class="content">

            <%-- Métricas rápidas --%>
            <div class="metrics">
                <div class="metric-card">
                    <div class="lbl">Módulos</div>
                    <div class="val">4</div>
                    <div class="sub">activos</div>
                </div>
                <div class="metric-card">
                    <div class="lbl">Clientes</div>
                    <div class="val"><a href="${pageContext.request.contextPath}/clientes" style="color:inherit;text-decoration:none">→</a></div>
                    <div class="sub">ver listado</div>
                </div>
                <div class="metric-card">
                    <div class="lbl">Barberos</div>
                    <div class="val"><a href="${pageContext.request.contextPath}/barberos" style="color:inherit;text-decoration:none">→</a></div>
                    <div class="sub">ver listado</div>
                </div>
                <div class="metric-card">
                    <div class="lbl">Citas</div>
                    <div class="val"><a href="${pageContext.request.contextPath}/citas" style="color:inherit;text-decoration:none">→</a></div>
                    <div class="sub">ver agenda</div>
                </div>
            </div>

            <%-- Accesos rápidos --%>
            <div class="card">
                <div class="card-header"><h3>Acciones rápidas</h3></div>
                <div class="card-body" style="display:flex;gap:12px;flex-wrap:wrap;">
                    <a href="${pageContext.request.contextPath}/citas?accion=nuevo" class="btn btn-primary">📅 Nueva cita</a>
                    <a href="${pageContext.request.contextPath}/clientes?accion=nuevo" class="btn btn-secondary">👤 Nuevo cliente</a>
                    <a href="${pageContext.request.contextPath}/barberos?accion=nuevo" class="btn btn-secondary">💈 Nuevo barbero</a>
                    <a href="${pageContext.request.contextPath}/servicios?accion=nuevo" class="btn btn-secondary">✂ Nuevo servicio</a>
                </div>
            </div>

            <%-- Info del sistema --%>
            <div class="card">
                <div class="card-header"><h3>Información del sistema</h3></div>
                <div class="card-body">
                    <table>
                        <tbody>
                        <tr><td style="color:#999;width:160px">Tecnología</td><td>Java Web (Servlets + JSP)</td></tr>
                        <tr><td style="color:#999">Base de datos</td><td>PostgreSQL</td></tr>
                        <tr><td style="color:#999">Arquitectura</td><td>MVC (Model – View – Controller)</td></tr>
                        <tr><td style="color:#999">Servidor</td><td>Apache Tomcat</td></tr>
                        </tbody>
                    </table>
                </div>
            </div>

        </div>
    </div>
</div>
</body>
</html>



