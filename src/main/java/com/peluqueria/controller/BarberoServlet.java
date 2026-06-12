package com.peluqueria.controller;

import com.peluqueria.dao.BarberoDAO;
import com.peluqueria.dao.UsuarioDAO;
import com.peluqueria.model.Barbero;
import com.peluqueria.model.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/barberos")
public class BarberoServlet extends HttpServlet {

    private final BarberoDAO  barberoDAO  = new BarberoDAO();
    private final UsuarioDAO  usuarioDAO  = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");

        try {
            if ("editar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("barbero", barberoDAO.buscarPorId(id));
                req.setAttribute("accion", "editar");

            } else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                barberoDAO.eliminar(id);
                resp.sendRedirect(req.getContextPath() + "/barberos?msg=eliminado");
                return;

            } else {
                req.setAttribute("accion", "nuevo");
            }

            req.setAttribute("barberos", barberoDAO.listarTodos());
            req.getRequestDispatcher("/barberos.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Error en BarberoServlet: " + e.getMessage(), e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String accion       = req.getParameter("accion");
        String nombre       = req.getParameter("nombre").trim();
        String especialidad = req.getParameter("especialidad").trim();
        String username     = req.getParameter("username") != null ? req.getParameter("username").trim() : "";
        String password     = req.getParameter("password") != null ? req.getParameter("password").trim() : "";

        // Validaciones
        if (nombre.isEmpty()) {
            reenviarConError(req, resp, "El nombre es obligatorio.", accion);
            return;
        }

        // Para nuevo barbero, username y password son obligatorios
        if ("nuevo".equals(accion) && (username.isEmpty() || password.isEmpty())) {
            reenviarConError(req, resp, "El usuario y contraseña son obligatorios.", accion);
            return;
        }

        try {
            if ("nuevo".equals(accion)) {
                // Verificar que el username no exista
                if (usuarioDAO.existeUsername(username)) {
                    reenviarConError(req, resp, "Ese nombre de usuario ya está en uso.", accion);
                    return;
                }

                // 1. Crear usuario con rol BARBERO
                Usuario u = new Usuario(0, username, password, "BARBERO", true);
                int usuarioId = usuarioDAO.insertar(u);

                // 2. Crear barbero vinculado al usuario
                Barbero b = new Barbero(0, nombre, especialidad);
                b.setUsuarioId(usuarioId);
                barberoDAO.insertar(b);

                resp.sendRedirect(req.getContextPath() + "/barberos?msg=creado");

            } else if ("editar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                barberoDAO.actualizar(new Barbero(id, nombre, especialidad));
                resp.sendRedirect(req.getContextPath() + "/barberos?msg=actualizado");
            }

        } catch (SQLException e) {
            throw new ServletException("Error en BarberoServlet: " + e.getMessage(), e);
        }
    }

    private void reenviarConError(HttpServletRequest req, HttpServletResponse resp,
                                  String mensaje, String accion)
            throws ServletException, IOException {
        try {
            req.setAttribute("error",    mensaje);
            req.setAttribute("accion",   accion);
            req.setAttribute("barberos", barberoDAO.listarTodos());
            req.getRequestDispatcher("/barberos.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
