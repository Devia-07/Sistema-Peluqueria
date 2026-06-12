<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt"  prefix="fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Servicios – BarberSys</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="wrapper">

    <aside class="sidebar">
        <div class="sidebar-logo"><h2>✂ BarberSys</h2><p>${sessionScope.usuario.username} · Admin</p></div>
        <nav>
            <a href="${pageContext.request.contextPath}/">                      <span class="ico">🏠</span> Inicio</a>
            <a href="${pageContext.request.contextPath}/citas">                 <span class="ico">📅</span> Citas</a>
            <a href="${pageContext.request.contextPath}/clientes">              <span class="ico">👤</span> Clientes</a>
            <a href="${pageContext.request.contextPath}/barberos">              <span class="ico">💈</span> Barberos</a>
            <a href="${pageContext.request.contextPath}/servicios" class="active"><span class="ico">✂</span> Servicios</a>
        </nav>
    </aside>

    <div class="main">
        <div class="topbar">
            <div><h1>Servicios</h1><p>Catálogo de precios y duraciones</p></div>
            <a href="${pageContext.request.contextPath}/servicios?accion=nuevo" class="btn btn-primary">+ Nuevo servicio</a>
        </div>

        <div class="content">

            <c:if test="${param.msg == 'creado'}">    <div class="alert alert-success">✓ Servicio registrado.</div></c:if>
            <c:if test="${param.msg == 'actualizado'}"><div class="alert alert-success">✓ Servicio actualizado.</div></c:if>
            <c:if test="${param.msg == 'eliminado'}"> <div class="alert alert-info">Servicio eliminado.</div></c:if>
            <c:if test="${not empty error}">          <div class="alert alert-danger">⚠ ${error}</div></c:if>

            <c:if test="${accion == 'nuevo' || accion == 'editar'}">
                <div class="card">
                    <div class="card-header">
                        <h3><c:choose><c:when test="${accion == 'editar'}">Editar servicio</c:when><c:otherwise>Nuevo servicio</c:otherwise></c:choose></h3>
                    </div>
                    <div class="card-body">
                        <form method="post" action="${pageContext.request.contextPath}/servicios">
                            <input type="hidden" name="accion" value="${accion}">
                            <c:if test="${accion == 'editar'}">
                                <input type="hidden" name="id" value="${servicio.id}">
                            </c:if>

                            <div class="form-group">
                                <label for="nombre">Nombre del servicio *</label>
                                <input type="text" id="nombre" name="nombre" class="form-control"
                                       value="${servicio.nombre}" required placeholder="Ej: Corte clásico">
                            </div>

                            <div class="form-row">
                                <div class="form-group">
                                    <label for="precio">Precio (COP) *</label>
                                    <input type="number" id="precio" name="precio" class="form-control"
                                           value="${servicio.precio}" required min="0" step="500"
                                           placeholder="15000">
                                </div>
                                <div class="form-group">
                                    <label for="duracion">Duración (minutos) *</label>
                                    <input type="number" id="duracion" name="duracion" class="form-control"
                                           value="${servicio.duracion}" required min="1"
                                           placeholder="30">
                                </div>
                            </div>

                            <div class="form-actions">
                                <button type="submit" class="btn btn-primary">
                                    <c:choose><c:when test="${accion == 'editar'}">Guardar cambios</c:when><c:otherwise>Registrar</c:otherwise></c:choose>
                                </button>
                                <a href="${pageContext.request.contextPath}/servicios" class="btn btn-secondary">Cancelar</a>
                            </div>
                        </form>
                    </div>
                </div>
            </c:if>

            <div class="card">
                <div class="card-header"><h3>Catálogo de servicios</h3></div>
                <table>
                    <thead>
                    <tr><th>#</th><th>Servicio</th><th>Precio</th><th>Duración</th><th>Acciones</th></tr>
                    </thead>
                    <tbody>
                    <c:choose>
                        <c:when test="${empty servicios}">
                            <tr><td colspan="5" style="text-align:center;color:#999;padding:24px">No hay servicios registrados.</td></tr>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="s" items="${servicios}">
                                <tr>
                                    <td style="color:#bbb">${s.id}</td>
                                    <td><strong>${s.nombre}</strong></td>
                                    <td>$<fmt:formatNumber value="${s.precio}" pattern="#,###"/></td>
                                    <td>${s.duracion} min</td>
                                    <td>
                                        <div class="actions">
                                            <a href="${pageContext.request.contextPath}/servicios?accion=editar&id=${s.id}" class="btn btn-warning btn-sm">Editar</a>
                                            <a href="${pageContext.request.contextPath}/servicios?accion=eliminar&id=${s.id}"
                                               class="btn btn-danger btn-sm"
                                               onclick="return confirm('¿Eliminar el servicio ${s.nombre}?')">Eliminar</a>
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