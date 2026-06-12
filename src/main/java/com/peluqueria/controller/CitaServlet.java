package com.peluqueria.controller;

import com.peluqueria.dao.*;
import com.peluqueria.model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.time.*;
import java.util.List;

@WebServlet("/citas")
public class CitaServlet extends HttpServlet {

    private final CitaDAO     citaDAO     = new CitaDAO();
    private final ClienteDAO  clienteDAO  = new ClienteDAO();
    private final BarberoDAO  barberoDAO  = new BarberoDAO();
    private final ServicioDAO servicioDAO = new ServicioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Usuario usuario = (Usuario) req.getSession().getAttribute("usuario");
        String accion   = req.getParameter("accion");

        try {
            // ── BARBERO: solo ve sus propias citas ────────────────────
            if (usuario.esBarbero()) {
                Barbero barbero = barberoDAO.buscarPorUsuarioId(usuario.getId());
                List<Cita> citas = barbero != null
                        ? citaDAO.listarPorBarbero(barbero.getId())
                        : List.of();
                req.setAttribute("citas",   citas);
                req.setAttribute("barbero", barbero);
                req.getRequestDispatcher("/citas.jsp").forward(req, resp);
                return;
            }

            // ── CLIENTE: solo sus citas y puede agendar ───────────────
            if (usuario.esCliente()) {
                Cliente cliente = clienteDAO.buscarPorUsuarioId(usuario.getId());
                cargarDatosFormulario(req);

                if ("cancelar".equals(accion)) {
                    int id = Integer.parseInt(req.getParameter("id"));
                    citaDAO.cancelar(id);
                    resp.sendRedirect(req.getContextPath() + "/citas?msg=cancelada");
                    return;
                }

                List<Cita> citas = cliente != null
                        ? citaDAO.listarPorCliente(cliente.getId())
                        : List.of();
                req.setAttribute("citas",   citas);
                req.setAttribute("cliente", cliente);
                req.setAttribute("accion",  "nuevo");
                req.getRequestDispatcher("/citas.jsp").forward(req, resp);
                return;
            }

            // ── ADMIN: acceso completo ────────────────────────────────
            cargarDatosFormulario(req);

            if ("editar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("cita",   citaDAO.buscarPorId(id));
                req.setAttribute("accion", "editar");

            } else if ("cancelar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                citaDAO.cancelar(id);
                resp.sendRedirect(req.getContextPath() + "/citas?msg=cancelada");
                return;

            } else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                citaDAO.eliminar(id);
                resp.sendRedirect(req.getContextPath() + "/citas?msg=eliminada");
                return;

            } else {
                req.setAttribute("accion", "nuevo");
            }

            req.setAttribute("citas", citaDAO.listarTodas());
            req.getRequestDispatcher("/citas.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Error en CitaServlet (GET): " + e.getMessage(), e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        Usuario usuario = (Usuario) req.getSession().getAttribute("usuario");
        String accion   = req.getParameter("accion");

        String clienteIdStr  = req.getParameter("clienteId");
        String barberoIdStr  = req.getParameter("barberoId");
        String servicioIdStr = req.getParameter("servicioId");
        String fechaStr      = req.getParameter("fecha");
        String horaStr       = req.getParameter("hora");
        String estado        = req.getParameter("estado");

        // Si es cliente, el clienteId se toma de la sesión
        if (usuario.esCliente()) {
            try {
                Cliente cliente = clienteDAO.buscarPorUsuarioId(usuario.getId());
                if (cliente != null) clienteIdStr = String.valueOf(cliente.getId());
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }

        if (clienteIdStr == null || barberoIdStr == null || servicioIdStr == null
                || fechaStr == null || horaStr == null
                || clienteIdStr.isEmpty() || barberoIdStr.isEmpty()
                || servicioIdStr.isEmpty() || fechaStr.isEmpty() || horaStr.isEmpty()) {
            try {
                reenviarConError(req, resp, "Todos los campos son obligatorios.", accion);
            } catch (SQLException e) { throw new ServletException(e); }
            return;
        }

        int clienteId, barberoId, servicioId;
        try {
            clienteId  = Integer.parseInt(clienteIdStr);
            barberoId  = Integer.parseInt(barberoIdStr);
            servicioId = Integer.parseInt(servicioIdStr);
        } catch (NumberFormatException e) {
            try { reenviarConError(req, resp, "Datos inválidos.", accion); }
            catch (SQLException ex) { throw new ServletException(ex); }
            return;
        }

        LocalDateTime fechaHora;
        try {
            fechaHora = LocalDateTime.of(LocalDate.parse(fechaStr), LocalTime.parse(horaStr));
        } catch (Exception e) {
            try { reenviarConError(req, resp, "Formato de fecha u hora inválido.", accion); }
            catch (SQLException ex) { throw new ServletException(ex); }
            return;
        }

        try {
            int excluirId = "editar".equals(accion)
                    ? Integer.parseInt(req.getParameter("id")) : 0;

            if (citaDAO.existeConflicto(barberoId, fechaHora, excluirId)) {
                reenviarConError(req, resp,
                        "⚠ El barbero ya tiene una cita a esa hora. Elige otro horario.", accion);
                return;
            }

            if (estado == null || estado.isEmpty()) estado = "PENDIENTE";

            if ("editar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                citaDAO.actualizar(new Cita(id, clienteId, barberoId, servicioId, fechaHora, estado));
                resp.sendRedirect(req.getContextPath() + "/citas?msg=actualizada");
            } else {
                citaDAO.insertar(new Cita(0, clienteId, barberoId, servicioId, fechaHora, estado));
                resp.sendRedirect(req.getContextPath() + "/citas?msg=creada");
            }

        } catch (SQLException e) {
            throw new ServletException("Error en CitaServlet (POST): " + e.getMessage(), e);
        }
    }

    private void cargarDatosFormulario(HttpServletRequest req) throws SQLException {
        req.setAttribute("clientes",  clienteDAO.listarTodos());
        req.setAttribute("barberos",  barberoDAO.listarTodos());
        req.setAttribute("servicios", servicioDAO.listarTodos());
    }

    private void reenviarConError(HttpServletRequest req, HttpServletResponse resp,
                                  String mensaje, String accion)
            throws SQLException, ServletException, IOException {
        req.setAttribute("error",  mensaje);
        req.setAttribute("accion", accion);
        cargarDatosFormulario(req);
        req.setAttribute("citas", citaDAO.listarTodas());
        if ("editar".equals(accion) && req.getParameter("id") != null) {
            req.setAttribute("cita", citaDAO.buscarPorId(Integer.parseInt(req.getParameter("id"))));
        }
        req.getRequestDispatcher("/citas.jsp").forward(req, resp);
    }
}