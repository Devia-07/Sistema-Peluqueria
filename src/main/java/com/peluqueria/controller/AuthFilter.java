package com.peluqueria.controller;

import com.peluqueria.model.Usuario;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    private static final String[] RUTAS_PUBLICAS = {
            "/login", "/registro", "/css/"
    };

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest  req  = (HttpServletRequest)  request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri  = req.getRequestURI();
        String ctx  = req.getContextPath();
        String ruta = uri.substring(ctx.length());

        // Rutas públicas — no requieren login
        for (String publica : RUTAS_PUBLICAS) {
            if (ruta.startsWith(publica)) {
                chain.doFilter(request, response);
                return;
            }
        }

        // Obtener usuario de sesión de forma segura
        Usuario usuario = null;
        HttpSession sesion = req.getSession(false);
        if (sesion != null) {
            Object obj = sesion.getAttribute("usuario");
            if (obj instanceof Usuario) {
                usuario = (Usuario) obj;
            } else if (obj != null) {
                // Sesión de versión anterior (classloader viejo) — limpiar
                sesion.invalidate();
                resp.sendRedirect(ctx + "/login");
                return;
            }
        }

        // Sin sesión → ir al login
        if (usuario == null) {
            resp.sendRedirect(ctx + "/login");
            return;
        }

        // Control de acceso por rol
        if (ruta.startsWith("/finanzas") && !usuario.esAdmin()) {
            resp.sendRedirect(ctx + "/login?error=acceso");
            return;
        }

        if (usuario.esBarbero() &&
                (ruta.startsWith("/clientes") || ruta.startsWith("/barberos") ||
                        ruta.startsWith("/servicios") || ruta.startsWith("/finanzas"))) {
            resp.sendRedirect(ctx + "/citas");
            return;
        }

        if (usuario.esCliente() &&
                (ruta.startsWith("/barberos") || ruta.startsWith("/servicios") ||
                        ruta.startsWith("/finanzas"))) {
            resp.sendRedirect(ctx + "/citas");
            return;
        }

        chain.doFilter(request, response);
    }
}