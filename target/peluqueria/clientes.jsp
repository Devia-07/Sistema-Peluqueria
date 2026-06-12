<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core"     prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Clientes – BarberSys</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="wrapper">

    <aside class="sidebar">
        <div class="sidebar-logo"><h2>✂ BarberSys</h2><p>${sessionScope.usuario.username} · Admin</p></div>
        <nav>
            <a href="${pageContext.request.contextPath}/">                    <span class="ico">🏠</span> Inicio</a>
            <a href="${pageContext.request.contextPath}/citas">               <span class="ico">📅</span> Citas</a>
            <a href="${pageContext.request.contextPath}/clientes" class="active"><span class="ico">👤</span> Clientes</a>
            <a href="${pageContext.request.contextPath}/barberos">            <span class="ico">💈</span> Barberos</a>
            <a href="${pageContext.request.contextPath}/servicios"><span class="ico">✂</span> Servicios</a>
            <a href="${pageContext.request.contextPath}/finanzas"><span class="ico">💰</span> Finanzas</a>
            <a href="${pageContext.request.contextPath}/logout" style="margin-top:auto"><span class="ico">🚪</span> Cerrar sesión</a>
        </nav>
    </aside>

    <div class="main">
        <div class="topbar">
            <div><h1>Clientes</h1><p>Registro y administración</p></div>
            <a href="${pageContext.request.contextPath}/clientes?accion=nuevo" class="btn btn-primary">+ Nuevo cliente</a>
        </div>

        <div class="content">

            <%-- Mensajes de retroalimentación --%>
            <c:if test="${param.msg == 'creado'}">
                <div class="alert alert-success">✓ Cliente registrado correctamente.</div>
            </c:if>
            <c:if test="${param.msg == 'actualizado'}">
                <div class="alert alert-success">✓ Cliente actualizado correctamente.</div>
            </c:if>
            <c:if test="${param.msg == 'eliminado'}">
                <div class="alert alert-info">Cliente eliminado.</div>
            </c:if>
            <c:if test="${not empty error}">
                <div class="alert alert-danger">⚠ ${error}</div>
            </c:if>

            <%-- Formulario nuevo / editar --%>
            <c:if test="${accion == 'nuevo' || accion == 'editar'}">
                <div class="card">
                    <div class="card-header">
                        <h3><c:choose><c:when test="${accion == 'editar'}">Editar cliente</c:when><c:otherwise>Nuevo cliente</c:otherwise></c:choose></h3>
                    </div>
                    <div class="card-body">
                        <form method="post" action="${pageContext.request.contextPath}/clientes">
                            <input type="hidden" name="accion" value="${accion}">
                            <c:if test="${accion == 'editar'}">
                                <input type="hidden" name="id" value="${cliente.id}">
                            </c:if>

                            <div class="form-row">
                                <div class="form-group">
                                    <label for="nombre">Nombre *</label>
                                    <input type="text" id="nombre" name="nombre" class="form-control"
                                           value="${cliente.nombre}" required placeholder="Nombre completo">
                                </div>
                                <div class="form-group">
                                    <label for="telefono">Teléfono</label>
                                    <input type="text" id="telefono" name="telefono" class="form-control"
                                           value="${cliente.telefono}" placeholder="310 234 5678">
                                </div>
                            </div>

                            <div class="form-group">
                                <label for="email">Email</label>
                                <input type="email" id="email" name="email" class="form-control"
                                       value="${cliente.email}" placeholder="correo@ejemplo.com">
                            </div>

                            <div class="form-actions">
                                <button type="submit" class="btn btn-primary">
                                    <c:choose><c:when test="${accion == 'editar'}">Guardar cambios</c:when><c:otherwise>Registrar</c:otherwise></c:choose>
                                </button>
                                <a href="${pageContext.request.contextPath}/clientes" class="btn btn-secondary">Cancelar</a>
                            </div>
                        </form>
                    </div>
                </div>
            </c:if>

            <%-- Tabla de clientes --%>
            <div class="card">
                <div class="card-header"><h3>Listado de clientes</h3></div>
                <table>
                    <thead>
                    <tr>
                        <th>#</th>
                        <th>Nombre</th>
                        <th>Teléfono</th>
                        <th>Email</th>
                        <th>Acciones</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:choose>
                        <c:when test="${empty clientes}">
                            <tr><td colspan="5" style="text-align:center;color:#999;padding:24px">No hay clientes registrados.</td></tr>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="c" items="${clientes}">
                                <tr>
                                    <td style="color:#bbb">${c.id}</td>
                                    <td><strong>${c.nombre}</strong></td>
                                    <td>${c.telefono}</td>
                                    <td>${c.email}</td>
                                    <td>
                                        <div class="actions">
                                            <a href="${pageContext.request.contextPath}/clientes?accion=editar&id=${c.id}" class="btn btn-warning btn-sm">Editar</a>
                                            <a href="${pageContext.request.contextPath}/clientes?accion=eliminar&id=${c.id}"
                                               class="btn btn-danger btn-sm"
                                               onclick="return confirm('¿Eliminar a ${c.nombre}?')">Eliminar</a>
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