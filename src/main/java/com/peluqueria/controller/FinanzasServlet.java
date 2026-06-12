package com.peluqueria.controller;

import com.peluqueria.dao.FinanzasDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/finanzas")
public class FinanzasServlet extends HttpServlet {

    private final FinanzasDAO dao = new FinanzasDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("gananciasTotales",    dao.gananciasTotales());
            req.setAttribute("gananciasHoy",        dao.gananciasHoy());
            req.setAttribute("gananciasSemana",     dao.gananciasSemana());
            req.setAttribute("gananciasMes",        dao.gananciasMes());
            req.setAttribute("citasPorEstado",      dao.citasPorEstado());
            req.setAttribute("totalClientes",       dao.totalClientes());
            req.setAttribute("totalBarberos",       dao.totalBarberos());
            req.setAttribute("servicioTop",         dao.servicioMasSolicitado());
            req.setAttribute("barberoTop",          dao.barberoMasCitas());
            req.setAttribute("gananciasPorMes",     dao.gananciasPorMes());

            req.getRequestDispatcher("/finanzas.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Error en FinanzasServlet: " + e.getMessage(), e);
        }
    }
}