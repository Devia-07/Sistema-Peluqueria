package com.peluqueria.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión a PostgreSQL.
 * Cambia los valores de URL, USUARIO y PASSWORD según tu entorno.
 */
public class ConexionBD {

    // ─── CONFIGURACIÓN ───────────────────────────────────────────────
    private static final String URL      = "jdbc:postgresql://localhost:5432/peluqueria";
    private static final String USUARIO  = "postgres";   // cambia si usas otro usuario
    private static final String PASSWORD = "lucas123";        // cambia por tu contraseña real
    // ────────────────────────────────────────────────────────────────

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver PostgreSQL no encontrado. "
                    + "Verifica que postgresql.jar esté en el classpath.", e);
        }
    }

    /**
     * Retorna una conexión activa a la base de datos.
     * El llamador es responsable de cerrarla (try-with-resources recomendado).
     */
    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}