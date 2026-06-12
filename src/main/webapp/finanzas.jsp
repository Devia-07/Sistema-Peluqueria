<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt"  prefix="fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Finanzas – BarberSys</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="wrapper">

  <aside class="sidebar">
    <div class="sidebar-logo"><h2>✂ BarberSys</h2><p>${sessionScope.usuario.username} · Admin</p></div>
    <nav>
      <a href="${pageContext.request.contextPath}/">                    <span class="ico">🏠</span> Inicio</a>
      <a href="${pageContext.request.contextPath}/citas">               <span class="ico">📅</span> Citas</a>
      <a href="${pageContext.request.contextPath}/clientes">            <span class="ico">👤</span> Clientes</a>
      <a href="${pageContext.request.contextPath}/barberos">            <span class="ico">💈</span> Barberos</a>
      <a href="${pageContext.request.contextPath}/servicios">           <span class="ico">✂</span> Servicios</a>
      <a href="${pageContext.request.contextPath}/finanzas" class="active"><span class="ico">💰</span> Finanzas</a>
      <a href="${pageContext.request.contextPath}/logout"  style="margin-top:auto"><span class="ico">🚪</span> Cerrar sesión</a>
    </nav>
  </aside>

  <div class="main">
    <div class="topbar">
      <div><h1>Finanzas</h1><p>Estadísticas y ganancias</p></div>
    </div>

    <div class="content">

      <%-- Métricas de ganancias --%>
      <div class="metrics" style="grid-template-columns:repeat(4,1fr)">
        <div class="metric-card">
          <div class="lbl">Ganancias totales</div>
          <div class="val" style="font-size:20px">$<fmt:formatNumber value="${gananciasTotales}" pattern="#,###"/></div>
          <div class="sub">citas confirmadas</div>
        </div>
        <div class="metric-card">
          <div class="lbl">Hoy</div>
          <div class="val" style="font-size:20px">$<fmt:formatNumber value="${gananciasHoy}" pattern="#,###"/></div>
          <div class="sub">confirmadas hoy</div>
        </div>
        <div class="metric-card">
          <div class="lbl">Esta semana</div>
          <div class="val" style="font-size:20px">$<fmt:formatNumber value="${gananciasSemana}" pattern="#,###"/></div>
          <div class="sub">desde el lunes</div>
        </div>
        <div class="metric-card">
          <div class="lbl">Este mes</div>
          <div class="val" style="font-size:20px">$<fmt:formatNumber value="${gananciasMes}" pattern="#,###"/></div>
          <div class="sub">mes actual</div>
        </div>
      </div>

      <div style="display:grid;grid-template-columns:1fr 1fr;gap:16px;margin-bottom:20px">

        <%-- Estado de citas --%>
        <div class="card">
          <div class="card-header"><h3>Citas por estado</h3></div>
          <div class="card-body">
            <table>
              <tbody>
              <c:forEach var="entry" items="${citasPorEstado}">
                <tr>
                  <td>
                    <c:choose>
                      <c:when test="${entry.key == 'CONFIRMADA'}"><span class="badge badge-success">Confirmada</span></c:when>
                      <c:when test="${entry.key == 'PENDIENTE'}"> <span class="badge badge-warning">Pendiente</span></c:when>
                      <c:otherwise>                               <span class="badge badge-danger">Cancelada</span></c:otherwise>
                    </c:choose>
                  </td>
                  <td><strong>${entry.value}</strong> citas</td>
                </tr>
              </c:forEach>
              </tbody>
            </table>
          </div>
        </div>

        <%-- Resumen general --%>
        <div class="card">
          <div class="card-header"><h3>Resumen general</h3></div>
          <div class="card-body">
            <table>
              <tbody>
              <tr><td style="color:#999">Total clientes</td>   <td><strong>${totalClientes}</strong></td></tr>
              <tr><td style="color:#999">Total barberos</td>   <td><strong>${totalBarberos}</strong></td></tr>
              <tr><td style="color:#999">Servicio más pedido</td><td><strong>${servicioTop}</strong></td></tr>
              <tr><td style="color:#999">Barbero más activo</td> <td><strong>${barberoTop}</strong></td></tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <%-- Ganancias por mes --%>
      <div class="card">
        <div class="card-header"><h3>Ganancias por mes (últimos 6 meses)</h3></div>
        <div class="card-body">
          <c:choose>
            <c:when test="${empty gananciasPorMes}">
              <p style="color:#999;text-align:center;padding:16px">No hay datos de citas confirmadas aún.</p>
            </c:when>
            <c:otherwise>
              <table>
                <thead>
                <tr><th>Mes</th><th>Ganancias</th><th>Barra</th></tr>
                </thead>
                <tbody>
                <c:forEach var="fila" items="${gananciasPorMes}">
                  <tr>
                    <td>${fila.mes}</td>
                    <td><strong>$<fmt:formatNumber value="${fila.total}" pattern="#,###"/></strong></td>
                    <td style="width:50%">
                      <div style="background:#e8f5e9;border-radius:4px;height:12px;overflow:hidden">
                        <div style="background:#2e7d32;height:100%;width:${fila.total > 0 ? '60' : '2'}%"></div>
                      </div>
                    </td>
                  </tr>
                </c:forEach>
                </tbody>
              </table>
            </c:otherwise>
          </c:choose>
        </div>
      </div>

    </div>
  </div>
</div>
</body>
</html>