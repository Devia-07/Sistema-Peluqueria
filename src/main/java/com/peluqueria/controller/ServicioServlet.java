package com.peluqueria.controller;

import com.peluqueria.dao.ServicioDAO;
import com.peluqueria.model.Servicio;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/servicios")
public class ServicioServlet extends HttpServlet {

    private final ServicioDAO dao = new ServicioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");

        try {
            if ("editar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("servicio", dao.buscarPorId(id));
                req.setAttribute("accion", "editar");

            } else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                dao.eliminar(id);
                resp.sendRedirect(req.getContextPath() + "/servicios?msg=eliminado");
                return;

            } else {
                req.setAttribute("accion", "nuevo");
            }

            req.setAttribute("servicios", dao.listarTodos());
            req.getRequestDispatcher("/servicios.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Error en ServicioServlet: " + e.getMessage(), e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String accion = req.getParameter("accion");
        String nombre = req.getParameter("nombre").trim();
        String precioStr   = req.getParameter("precio")  .trim();
        String duracionStr = req.getParameter("duracion").trim();

        // Validaciones
        if (nombre.isEmpty() || precioStr.isEmpty() || duracionStr.isEmpty()) {
            req.setAttribute("error", "Todos los campos son obligatorios.");
            req.setAttribute("accion", accion);
            try { req.setAttribute("servicios", dao.listarTodos()); }
            catch (SQLException ex) { throw new ServletException(ex); }
            req.getRequestDispatcher("/servicios.jsp").forward(req, resp);
            return;
        }

        double precio;
        int    duracion;
        try {
            precio   = Double.parseDouble(precioStr);
            duracion = Integer.parseInt(duracionStr);
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Precio y duración deben ser números válidos.");
            req.setAttribute("accion", accion);
            try { req.setAttribute("servicios", dao.listarTodos()); }
            catch (SQLException ex) { throw new ServletException(ex); }
            req.getRequestDispatcher("/servicios.jsp").forward(req, resp);
            return;
        }

        if (precio < 0 || duracion <= 0) {
            req.setAttribute("error", "El precio debe ser positivo y la duración mayor a 0.");
            req.setAttribute("accion", accion);
            try { req.setAttribute("servicios", dao.listarTodos()); }
            catch (SQLException ex) { throw new ServletException(ex); }
            req.getRequestDispatcher("/servicios.jsp").forward(req, resp);
            return;
        }

        try {
            if ("editar".equals(accion)) {
                int id = Integer.parseInt(req.getParameter("id"));
                dao.actualizar(new Servicio(id, nombre, precio, duracion));
                resp.sendRedirect(req.getContextPath() + "/servicios?msg=actualizado");
            } else {
                dao.insertar(new Servicio(0, nombre, precio, duracion));
                resp.sendRedirect(req.getContextPath() + "/servicios?msg=creado");
            }
        } catch (SQLException e) {
            throw new ServletException("Error en ServicioServlet: " + e.getMessage(), e);
        }
    }
}