package com.peluqueria.controller;

import com.peluqueria.dao.ClienteDAO;
import com.peluqueria.model.Cliente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/clientes")
public class ClienteServlet extends HttpServlet {

    private final ClienteDAO dao = new ClienteDAO();

    // ── GET: listar, o preparar formulario de edición ────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");

        try {
            if ("editar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Cliente c = dao.buscarPorId(id);
                req.setAttribute("cliente", c);
                req.setAttribute("accion", "editar");

            } else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                dao.eliminar(id);
                resp.sendRedirect(req.getContextPath() + "/clientes?msg=eliminado");
                return;

            } else {
                // accion=nuevo → mostrar formulario vacío
                req.setAttribute("accion", "nuevo");
            }

            // Siempre pasar la lista actualizada
            List<Cliente> lista = dao.listarTodos();
            req.setAttribute("clientes", lista);
            req.getRequestDispatcher("/clientes.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Error en ClienteServlet (GET): " + e.getMessage(), e);
        }
    }

    // ── POST: guardar (insertar o actualizar) ────────────────────────
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String accion   = req.getParameter("accion");
        String nombre   = req.getParameter("nombre")  .trim();
        String telefono = req.getParameter("telefono").trim();
        String email    = req.getParameter("email")   .trim();

        // Validaciones básicas
        if (nombre.isEmpty()) {
            reenviarConError(req, resp, "El nombre no puede estar vacío.", accion);
            return;
        }
        if (!telefono.isEmpty() && !telefono.matches("[0-9 +\\-()]{7,20}")) {
            reenviarConError(req, resp, "Teléfono inválido.", accion);
            return;
        }

        try {
            if ("editar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                dao.actualizar(new Cliente(id, nombre, telefono, email));
                resp.sendRedirect(req.getContextPath() + "/clientes?msg=actualizado");
            } else {
                dao.insertar(new Cliente(0, nombre, telefono, email));
                resp.sendRedirect(req.getContextPath() + "/clientes?msg=creado");
            }
        } catch (SQLException e) {
            throw new ServletException("Error en ClienteServlet (POST): " + e.getMessage(), e);
        }
    }

    // ── Helper ────────────────────────────────────────────────────────
    private void reenviarConError(HttpServletRequest req, HttpServletResponse resp,
                                  String mensaje, String accion)
            throws ServletException, IOException {
        try {
            req.setAttribute("error", mensaje);
            req.setAttribute("accion", accion);
            req.setAttribute("clientes", dao.listarTodos());

            if ("editar".equals(accion) && req.getParameter("id") != null) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("cliente", dao.buscarPorId(id));
            }
            req.getRequestDispatcher("/clientes.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}