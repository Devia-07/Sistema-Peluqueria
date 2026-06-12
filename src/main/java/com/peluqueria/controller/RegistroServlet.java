package com.peluqueria.controller;

import com.peluqueria.dao.ClienteDAO;
import com.peluqueria.dao.UsuarioDAO;
import com.peluqueria.model.Cliente;
import com.peluqueria.model.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    private final UsuarioDAO  usuarioDAO = new UsuarioDAO();
    private final ClienteDAO  clienteDAO = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/registro.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String username = req.getParameter("username").trim();
        String password = req.getParameter("password").trim();
        String confirmar= req.getParameter("confirmar").trim();
        String nombre   = req.getParameter("nombre")  .trim();
        String telefono = req.getParameter("telefono").trim();
        String email    = req.getParameter("email")   .trim();

        // Validaciones
        if (username.isEmpty() || password.isEmpty() || nombre.isEmpty()) {
            req.setAttribute("error", "Usuario, contraseña y nombre son obligatorios.");
            req.getRequestDispatcher("/registro.jsp").forward(req, resp);
            return;
        }

        if (!password.equals(confirmar)) {
            req.setAttribute("error", "Las contraseñas no coinciden.");
            req.getRequestDispatcher("/registro.jsp").forward(req, resp);
            return;
        }

        if (password.length() < 4) {
            req.setAttribute("error", "La contraseña debe tener al menos 4 caracteres.");
            req.getRequestDispatcher("/registro.jsp").forward(req, resp);
            return;
        }

        try {
            if (usuarioDAO.existeUsername(username)) {
                req.setAttribute("error", "Ese nombre de usuario ya está en uso.");
                req.getRequestDispatcher("/registro.jsp").forward(req, resp);
                return;
            }

            // 1. Crear usuario con rol CLIENTE
            Usuario u = new Usuario(0, username, password, "CLIENTE", true);
            int usuarioId = usuarioDAO.insertar(u);

            // 2. Crear el cliente vinculado al usuario
            Cliente c = new Cliente(0, nombre, telefono, email);
            c.setUsuarioId(usuarioId);
            clienteDAO.insertar(c);

            resp.sendRedirect(req.getContextPath() + "/login?msg=registro");

        } catch (SQLException e) {
            throw new ServletException("Error en RegistroServlet: " + e.getMessage(), e);
        }
    }
}