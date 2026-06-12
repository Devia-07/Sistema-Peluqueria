package com.peluqueria.dao;

import java.sql.*;
import java.util.*;

public class FinanzasDAO {

    // ── GANANCIAS TOTALES ─────────────────────────────────────────────
    public double gananciasTotales() throws SQLException {
        String sql = """
            SELECT COALESCE(SUM(s.precio), 0)
            FROM cita c
            JOIN servicio s ON s.id = c.servicio_id
            WHERE c.estado = 'CONFIRMADA'
            """;
        return ejecutarDouble(sql);
    }

    // ── GANANCIAS HOY ─────────────────────────────────────────────────
    public double gananciasHoy() throws SQLException {
        String sql = """
            SELECT COALESCE(SUM(s.precio), 0)
            FROM cita c
            JOIN servicio s ON s.id = c.servicio_id
            WHERE c.estado = 'CONFIRMADA'
              AND DATE(c.fecha_hora) = CURRENT_DATE
            """;
        return ejecutarDouble(sql);
    }

    // ── GANANCIAS ESTE MES ────────────────────────────────────────────
    public double gananciasMes() throws SQLException {
        String sql = """
            SELECT COALESCE(SUM(s.precio), 0)
            FROM cita c
            JOIN servicio s ON s.id = c.servicio_id
            WHERE c.estado = 'CONFIRMADA'
              AND EXTRACT(MONTH FROM c.fecha_hora) = EXTRACT(MONTH FROM CURRENT_DATE)
              AND EXTRACT(YEAR  FROM c.fecha_hora) = EXTRACT(YEAR  FROM CURRENT_DATE)
            """;
        return ejecutarDouble(sql);
    }

    // ── GANANCIAS ESTA SEMANA ─────────────────────────────────────────
    public double gananciasSemana() throws SQLException {
        String sql = """
            SELECT COALESCE(SUM(s.precio), 0)
            FROM cita c
            JOIN servicio s ON s.id = c.servicio_id
            WHERE c.estado = 'CONFIRMADA'
              AND c.fecha_hora >= DATE_TRUNC('week', CURRENT_DATE)
            """;
        return ejecutarDouble(sql);
    }

    // ── CONTEO DE CITAS POR ESTADO ────────────────────────────────────
    public Map<String, Integer> citasPorEstado() throws SQLException {
        Map<String, Integer> mapa = new LinkedHashMap<>();
        mapa.put("CONFIRMADA", 0);
        mapa.put("PENDIENTE",  0);
        mapa.put("CANCELADA",  0);

        String sql = "SELECT estado, COUNT(*) AS total FROM cita GROUP BY estado";

        try (Connection con = ConexionBD.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {

            while (rs.next()) {
                mapa.put(rs.getString("estado"), rs.getInt("total"));
            }
        }
        return mapa;
    }

    // ── TOTAL CLIENTES Y BARBEROS ─────────────────────────────────────
    public int totalClientes() throws SQLException {
        return (int) ejecutarDouble("SELECT COUNT(*) FROM cliente");
    }

    public int totalBarberos() throws SQLException {
        return (int) ejecutarDouble("SELECT COUNT(*) FROM barbero");
    }

    // ── SERVICIO MÁS SOLICITADO ───────────────────────────────────────
    public String servicioMasSolicitado() throws SQLException {
        String sql = """
            SELECT s.nombre, COUNT(*) AS total
            FROM cita c
            JOIN servicio s ON s.id = c.servicio_id
            WHERE c.estado <> 'CANCELADA'
            GROUP BY s.nombre
            ORDER BY total DESC
            LIMIT 1
            """;

        try (Connection con = ConexionBD.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {

            if (rs.next()) return rs.getString("nombre") + " (" + rs.getInt("total") + " citas)";
        }
        return "Sin datos";
    }

    // ── BARBERO CON MÁS CITAS ────────────────────────────────────────
    public String barberoMasCitas() throws SQLException {
        String sql = """
            SELECT b.nombre, COUNT(*) AS total
            FROM cita c
            JOIN barbero b ON b.id = c.barbero_id
            WHERE c.estado <> 'CANCELADA'
            GROUP BY b.nombre
            ORDER BY total DESC
            LIMIT 1
            """;

        try (Connection con = ConexionBD.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {

            if (rs.next()) return rs.getString("nombre") + " (" + rs.getInt("total") + " citas)";
        }
        return "Sin datos";
    }

    // ── GANANCIAS POR MES (últimos 6 meses) ───────────────────────────
    public List<Map<String, Object>> gananciasPorMes() throws SQLException {
        List<Map<String, Object>> lista = new ArrayList<>();
        String sql = """
            SELECT TO_CHAR(c.fecha_hora, 'Mon YYYY') AS mes,
                   EXTRACT(YEAR  FROM c.fecha_hora) AS anio,
                   EXTRACT(MONTH FROM c.fecha_hora) AS nmes,
                   COALESCE(SUM(s.precio), 0) AS total
            FROM cita c
            JOIN servicio s ON s.id = c.servicio_id
            WHERE c.estado = 'CONFIRMADA'
              AND c.fecha_hora >= DATE_TRUNC('month', CURRENT_DATE) - INTERVAL '5 months'
            GROUP BY mes, anio, nmes
            ORDER BY anio, nmes
            """;

        try (Connection con = ConexionBD.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {

            while (rs.next()) {
                Map<String, Object> fila = new LinkedHashMap<>();
                fila.put("mes",   rs.getString("mes"));
                fila.put("total", rs.getDouble("total"));
                lista.add(fila);
            }
        }
        return lista;
    }

    // ── HELPER ────────────────────────────────────────────────────────
    private double ejecutarDouble(String sql) throws SQLException {
        try (Connection con = ConexionBD.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {

            if (rs.next()) return rs.getDouble(1);
        }
        return 0;
    }
}