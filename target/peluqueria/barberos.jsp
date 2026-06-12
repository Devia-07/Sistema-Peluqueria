<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Barberos – BarberSys</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="wrapper">

    <aside class="sidebar">
        <div class="sidebar-logo">
            <h2>✂ BarberSys</h2>
            <p>${sessionScope.usuario.username} · Admin</p>
        </div>
        <nav>
            <a href="${pageContext.request.contextPath}/"><span class="ico">🏠</span> Inicio</a>
            <a href="${pageContext.request.contextPath}/citas"><span class="ico">📅</span> Citas</a>
            <a href="${pageContext.request.contextPath}/clientes"><span class="ico">👤</span> Clientes</a>
            <a href="${pageContext.request.contextPath}/barberos" class="active"><span class="ico">💈</span> Barberos</a>
            <a href="${pageContext.request.contextPath}/servicios"><span class="ico">✂</span> Servicios</a>
            <a href="${pageContext.request.contextPath}/finanzas"><span class="ico">💰</span> Finanzas</a>
            <a href="${pageContext.request.contextPath}/logout" style="margin-top:auto"><span class="ico">🚪</span> Cerrar sesión</a>
        </nav>
    </aside>

    <div class="main">
        <div class="topbar">
            <div><h1>Barberos</h1><p>Personal de la peluquería</p></div>
            <a href="${pageContext.request.contextPath}/barberos?accion=nuevo" class="btn btn-primary">+ Nuevo barbero</a>
        </div>

        <div class="content">

            <c:if test="${param.msg == 'creado'}">    <div class="alert alert-success">✓ Barbero registrado con su usuario de acceso.</div></c:if>
            <c:if test="${param.msg == 'actualizado'}"><div class="alert alert-success">✓ Barbero actualizado.</div></c:if>
            <c:if test="${param.msg == 'eliminado'}"> <div class="alert alert-info">Barbero eliminado.</div></c:if>
            <c:if test="${not empty error}">          <div class="alert alert-danger">⚠ ${error}</div></c:if>

            <c:if test="${accion == 'nuevo' || accion == 'editar'}">
                <div class="card">
                    <div class="card-header">
                        <h3><c:choose><c:when test="${accion == 'editar'}">Editar barbero</c:when><c:otherwise>Nuevo barbero</c:otherwise></c:choose></h3>
                    </div>
                    <div class="card-body">
                        <form method="post" action="${pageContext.request.contextPath}/barberos">
                            <input type="hidden" name="accion" value="${accion}">
                            <c:if test="${accion == 'editar'}">
                                <input type="hidden" name="id" value="${barbero.id}">
                            </c:if>

                            <div class="form-row">
                                <div class="form-group">
                                    <label for="nombre">Nombre *</label>
                                    <input type="text" id="nombre" name="nombre" class="form-control"
                                           value="${barbero.nombre}" required placeholder="Nombre completo">
                                </div>
                                <div class="form-group">
                                    <label for="especialidad">Especialidad *</label>
                                    <input type="text" id="especialidad" name="especialidad" class="form-control"
                                           value="${barbero.especialidad}" required placeholder="Ej: Corte clásico, Barba...">
                                </div>
                            </div>

                                <%-- Credenciales solo al crear, no al editar --%>
                            <c:if test="${accion == 'nuevo'}">
                                <div class="form-row">
                                    <div class="form-group">
                                        <label for="username">Usuario de acceso *</label>
                                        <input type="text" id="username" name="username" class="form-control"
                                               required placeholder="Ej: carlos_m">
                                    </div>
                                    <div class="form-group">
                                        <label for="password">Contraseña *</label>
                                        <input type="password" id="password" name="password" class="form-control"
                                               required placeholder="Contraseña de acceso">
                                    </div>
                                </div>
                                <p style="font-size:12px;color:#999;margin-top:-8px">
                                    El barbero usará estas credenciales para iniciar sesión y ver sus citas.
                                </p>
                            </c:if>

                            <div class="form-actions">
                                <button type="submit" class="btn btn-primary">
                                    <c:choose><c:when test="${accion == 'editar'}">Guardar cambios</c:when><c:otherwise>Registrar barbero</c:otherwise></c:choose>
                                </button>
                                <a href="${pageContext.request.contextPath}/barberos" class="btn btn-secondary">Cancelar</a>
                            </div>
                        </form>
                    </div>
                </div>
            </c:if>

            <div class="card">
                <div class="card-header"><h3>Listado de barberos</h3></div>
                <table>
                    <thead>
                    <tr><th>#</th><th>Nombre</th><th>Especialidad</th><th>Usuario</th><th>Acciones</th></tr>
                    </thead>
                    <tbody>
                    <c:choose>
                        <c:when test="${empty barberos}">
                            <tr><td colspan="5" style="text-align:center;color:#999;padding:24px">No hay barberos registrados.</td></tr>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="b" items="${barberos}">
                                <tr>
                                    <td style="color:#bbb">${b.id}</td>
                                    <td><strong>${b.nombre}</strong></td>
                                    <td>${b.especialidad}</td>
                                    <td style="color:#999">${b.usuarioId > 0 ? '✓ Creado' : '—'}</td>
                                    <td>
                                        <div class="actions">
                                            <a href="${pageContext.request.contextPath}/barberos?accion=editar&id=${b.id}" class="btn btn-warning btn-sm">Editar</a>
                                            <a href="${pageContext.request.contextPath}/barberos?accion=eliminar&id=${b.id}"
                                               class="btn btn-danger btn-sm"
                                               onclick="return confirm('¿Eliminar a ${b.nombre}?')">Eliminar</a>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                    </tbody>
                </table>
            </div>

        </div>
    </div>
</div>
</body>
</html>
