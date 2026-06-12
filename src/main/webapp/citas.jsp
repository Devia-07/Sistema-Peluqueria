<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Citas – BarberSys</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="wrapper">

    <aside class="sidebar">
        <div class="sidebar-logo">
            <h2>✂ BarberSys</h2>
            <p>${sessionScope.usuario.username} · ${sessionScope.usuario.rol}</p>
        </div>
        <nav>
            <c:if test="${sessionScope.usuario.rol == 'ADMIN'}">
                <a href="${pageContext.request.contextPath}/"><span class="ico">🏠</span> Inicio</a>
            </c:if>
            <a href="${pageContext.request.contextPath}/citas" class="active"><span class="ico">📅</span> Citas</a>
            <c:if test="${sessionScope.usuario.rol == 'ADMIN'}">
                <a href="${pageContext.request.contextPath}/clientes"><span class="ico">👤</span> Clientes</a>
                <a href="${pageContext.request.contextPath}/barberos"><span class="ico">💈</span> Barberos</a>
                <a href="${pageContext.request.contextPath}/servicios"><span class="ico">✂</span> Servicios</a>
                <a href="${pageContext.request.contextPath}/finanzas"><span class="ico">💰</span> Finanzas</a>
            </c:if>
            <a href="${pageContext.request.contextPath}/logout" style="margin-top:auto"><span class="ico">🚪</span> Cerrar sesión</a>
        </nav>
    </aside>

    <div class="main">
        <div class="topbar">
            <div>
                <h1>Citas</h1>
                <p>
                    <c:choose>
                        <c:when test="${sessionScope.usuario.rol == 'BARBERO'}">Mis citas asignadas</c:when>
                        <c:when test="${sessionScope.usuario.rol == 'CLIENTE'}">Mis citas</c:when>
                        <c:otherwise>Agenda de citas y disponibilidad</c:otherwise>
                    </c:choose>
                </p>
            </div>
            <c:if test="${sessionScope.usuario.rol == 'ADMIN' || sessionScope.usuario.rol == 'CLIENTE'}">
                <a href="${pageContext.request.contextPath}/citas?accion=nuevo" class="btn btn-primary">+ Agendar cita</a>
            </c:if>
        </div>

        <div class="content">

            <c:if test="${param.msg == 'creada'}">    <div class="alert alert-success">✓ Cita agendada correctamente.</div></c:if>
            <c:if test="${param.msg == 'actualizada'}"><div class="alert alert-success">✓ Cita actualizada.</div></c:if>
            <c:if test="${param.msg == 'cancelada'}"> <div class="alert alert-info">Cita cancelada.</div></c:if>
            <c:if test="${param.msg == 'eliminada'}"> <div class="alert alert-info">Cita eliminada.</div></c:if>
            <c:if test="${not empty error}">          <div class="alert alert-danger">⚠ ${error}</div></c:if>

            <%-- Formulario agendar (ADMIN y CLIENTE) --%>
            <c:if test="${(accion == 'nuevo' || accion == 'editar') && sessionScope.usuario.rol != 'BARBERO'}">
                <div class="card">
                    <div class="card-header">
                        <h3><c:choose><c:when test="${accion == 'editar'}">Editar cita</c:when><c:otherwise>Agendar nueva cita</c:otherwise></c:choose></h3>
                    </div>
                    <div class="card-body">
                        <form method="post" action="${pageContext.request.contextPath}/citas">
                            <input type="hidden" name="accion" value="${accion}">
                            <c:if test="${accion == 'editar'}">
                                <input type="hidden" name="id" value="${cita.id}">
                            </c:if>

                                <%-- Selector de cliente solo para ADMIN --%>
                            <c:if test="${sessionScope.usuario.rol == 'ADMIN'}">
                                <div class="form-row">
                                    <div class="form-group">
                                        <label for="clienteId">Cliente *</label>
                                        <select id="clienteId" name="clienteId" class="form-control" required>
                                            <option value="">-- Selecciona un cliente --</option>
                                            <c:forEach var="cl" items="${clientes}">
                                                <option value="${cl.id}" <c:if test="${cita.clienteId == cl.id}">selected</c:if>>${cl.nombre}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                    <div class="form-group">
                                        <label for="barberoId">Barbero *</label>
                                        <select id="barberoId" name="barberoId" class="form-control" required>
                                            <option value="">-- Selecciona un barbero --</option>
                                            <c:forEach var="b" items="${barberos}">
                                                <option value="${b.id}" <c:if test="${cita.barberoId == b.id}">selected</c:if>>${b.nombre}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                </div>
                            </c:if>

                                <%-- Cliente solo elige barbero --%>
                            <c:if test="${sessionScope.usuario.rol == 'CLIENTE'}">
                                <div class="form-group">
                                    <label for="barberoId">Barbero *</label>
                                    <select id="barberoId" name="barberoId" class="form-control" required>
                                        <option value="">-- Selecciona un barbero --</option>
                                        <c:forEach var="b" items="${barberos}">
                                            <option value="${b.id}">${b.nombre} — ${b.especialidad}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                            </c:if>

                            <div class="form-group">
                                <label for="servicioId">Servicio *</label>
                                <select id="servicioId" name="servicioId" class="form-control" required>
                                    <option value="">-- Selecciona un servicio --</option>
                                    <c:forEach var="s" items="${servicios}">
                                        <option value="${s.id}" <c:if test="${cita.servicioId == s.id}">selected</c:if>>${s.nombre} — ${s.duracion} min</option>
                                    </c:forEach>
                                </select>
                            </div>

                            <div class="form-row">
                                <div class="form-group">
                                    <label for="fecha">Fecha *</label>
                                    <input type="date" id="fecha" name="fecha" class="form-control" value="${cita.fechaISO}" required>
                                </div>
                                <div class="form-group">
                                    <label for="hora">Hora *</label>
                                    <input type="time" id="hora" name="hora" class="form-control" value="${cita.horaISO}" required step="1800">
                                </div>
                            </div>

                            <c:if test="${accion == 'editar' && sessionScope.usuario.rol == 'ADMIN'}">
                                <div class="form-group">
                                    <label for="estado">Estado</label>
                                    <select id="estado" name="estado" class="form-control">
                                        <option value="PENDIENTE"  <c:if test="${cita.estado == 'PENDIENTE'}">selected</c:if>>Pendiente</option>
                                        <option value="CONFIRMADA" <c:if test="${cita.estado == 'CONFIRMADA'}">selected</c:if>>Confirmada</option>
                                        <option value="CANCELADA"  <c:if test="${cita.estado == 'CANCELADA'}">selected</c:if>>Cancelada</option>
                                    </select>
                                </div>
                            </c:if>

                            <div class="form-actions">
                                <button type="submit" class="btn btn-primary">
                                    <c:choose><c:when test="${accion == 'editar'}">Guardar cambios</c:when><c:otherwise>Agendar cita</c:otherwise></c:choose>
                                </button>
                                <a href="${pageContext.request.contextPath}/citas" class="btn btn-secondary">Cancelar</a>
                            </div>
                        </form>
                    </div>
                </div>
            </c:if>

            <%-- Tabla de citas --%>
            <div class="card">
                <div class="card-header"><h3>
                    <c:choose>
                        <c:when test="${sessionScope.usuario.rol == 'BARBERO'}">Mis citas asignadas</c:when>
                        <c:when test="${sessionScope.usuario.rol == 'CLIENTE'}">Mi historial de citas</c:when>
                        <c:otherwise>Listado de citas</c:otherwise>
                    </c:choose>
                </h3></div>
                <table>
                    <thead>
                    <tr>
                        <th>Fecha y hora</th>
                        <c:if test="${sessionScope.usuario.rol != 'CLIENTE'}"><th>Cliente</th></c:if>
                        <c:if test="${sessionScope.usuario.rol != 'BARBERO'}"><th>Barbero</th></c:if>
                        <th>Servicio</th>
                        <th>Estado</th>
                        <th>Acciones</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:choose>
                        <c:when test="${empty citas}">
                            <tr><td colspan="6" style="text-align:center;color:#999;padding:24px">No hay citas registradas.</td></tr>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="c" items="${citas}">
                                <tr>
                                    <td><strong>${c.fechaHoraFormateada}</strong></td>
                                    <c:if test="${sessionScope.usuario.rol != 'CLIENTE'}"><td>${c.clienteNombre}</td></c:if>
                                    <c:if test="${sessionScope.usuario.rol != 'BARBERO'}"><td>${c.barberoNombre}</td></c:if>
                                    <td>${c.servicioNombre}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${c.estado == 'CONFIRMADA'}"><span class="badge badge-success">Confirmada</span></c:when>
                                            <c:when test="${c.estado == 'PENDIENTE'}"> <span class="badge badge-warning">Pendiente</span></c:when>
                                            <c:otherwise>                              <span class="badge badge-danger">Cancelada</span></c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <div class="actions">
                                            <c:if test="${sessionScope.usuario.rol == 'ADMIN'}">
                                                <a href="${pageContext.request.contextPath}/citas?accion=editar&id=${c.id}" class="btn btn-warning btn-sm">Editar</a>
                                            </c:if>
                                            <c:if test="${c.estado != 'CANCELADA'}">
                                                <a href="${pageContext.request.contextPath}/citas?accion=cancelar&id=${c.id}"
                                                   class="btn btn-secondary btn-sm"
                                                   onclick="return confirm('¿Cancelar esta cita?')">Cancelar</a>
                                            </c:if>
                                            <c:if test="${sessionScope.usuario.rol == 'ADMIN'}">
                                                <a href="${pageContext.request.contextPath}/citas?accion=eliminar&id=${c.id}"
                                                   class="btn btn-danger btn-sm"
                                                   onclick="return confirm('¿Eliminar esta cita?')">Eliminar</a>
                                            </c:if>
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
