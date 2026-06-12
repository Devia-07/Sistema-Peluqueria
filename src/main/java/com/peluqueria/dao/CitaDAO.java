package com.peluqueria.dao;

import com.peluqueria.model.Cita;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    // ── LISTAR TODAS (con JOIN para traer nombres) ────────────────────
    public List<Cita> listarTodas() throws SQLException {
        List<Cita> lista = new ArrayList<>();
        String sql = """
            SELECT c.id, c.cliente_id, c.barbero_id, c.servicio_id,
                   c.fecha_hora, c.estado,
                   cl.nombre  AS cliente_nombre,
                   b.nombre   AS barbero_nombre,
                   s.nombre   AS servicio_nombre
            FROM cita c
            JOIN cliente  cl ON cl.id = c.cliente_id
            JOIN barbero  b  ON b.id  = c.barbero_id
            JOIN servicio s  ON s.id  = c.servicio_id
            ORDER BY c.fecha_hora DESC
            """;

        try (Connection con = ConexionBD.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {

            while (rs.next()) lista.add(mapearConNombres(rs));
        }
        return lista;
    }

    // ── BUSCAR POR ID ────────────────────────────────────────────────
    public Cita buscarPorId(int id) throws SQLException {
        String sql = """
            SELECT c.id, c.cliente_id, c.barbero_id, c.servicio_id,
                   c.fecha_hora, c.estado,
                   cl.nombre AS cliente_nombre,
                   b.nombre  AS barbero_nombre,
                   s.nombre  AS servicio_nombre
            FROM cita c
            JOIN cliente  cl ON cl.id = c.cliente_id
            JOIN barbero  b  ON b.id  = c.barbero_id
            JOIN servicio s  ON s.id  = c.servicio_id
            WHERE c.id = ?
            """;

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapearConNombres(rs);
            }
        }
        return null;
    }

    // ── INSERTAR ─────────────────────────────────────────────────────
    public void insertar(Cita cita) throws SQLException {
        String sql = """
            INSERT INTO cita (cliente_id, barbero_id, servicio_id, fecha_hora, estado)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt      (1, cita.getClienteId());
            ps.setInt      (2, cita.getBarberoId());
            ps.setInt      (3, cita.getServicioId());
            ps.setTimestamp(4, Timestamp.valueOf(cita.getFechaHora()));
            ps.setString   (5, cita.getEstado());
            ps.executeUpdate();
        }
    }

    // ── ACTUALIZAR ───────────────────────────────────────────────────
    public void actualizar(Cita cita) throws SQLException {
        String sql = """
            UPDATE cita
            SET cliente_id = ?, barbero_id = ?, servicio_id = ?, fecha_hora = ?, estado = ?
            WHERE id = ?
            """;

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt      (1, cita.getClienteId());
            ps.setInt      (2, cita.getBarberoId());
            ps.setInt      (3, cita.getServicioId());
            ps.setTimestamp(4, Timestamp.valueOf(cita.getFechaHora()));
            ps.setString   (5, cita.getEstado());
            ps.setInt      (6, cita.getId());
            ps.executeUpdate();
        }
    }

    // ── LISTAR POR BARBERO ───────────────────────────────────────────
    public List<Cita> listarPorBarbero(int barberoId) throws SQLException {
        List<Cita> lista = new ArrayList<>();
        String sql = """
            SELECT c.id, c.cliente_id, c.barbero_id, c.servicio_id,
                   c.fecha_hora, c.estado,
                   cl.nombre AS cliente_nombre,
                   b.nombre  AS barbero_nombre,
                   s.nombre  AS servicio_nombre
            FROM cita c
            JOIN cliente  cl ON cl.id = c.cliente_id
            JOIN barbero  b  ON b.id  = c.barbero_id
            JOIN servicio s  ON s.id  = c.servicio_id
            WHERE c.barbero_id = ?
            ORDER BY c.fecha_hora DESC
            """;
        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, barberoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapearConNombres(rs));
            }
        }
        return lista;
    }

    // ── LISTAR POR CLIENTE ────────────────────────────────────────────
    public List<Cita> listarPorCliente(int clienteId) throws SQLException {
        List<Cita> lista = new ArrayList<>();
        String sql = """
            SELECT c.id, c.cliente_id, c.barbero_id, c.servicio_id,
                   c.fecha_hora, c.estado,
                   cl.nombre AS cliente_nombre,
                   b.nombre  AS barbero_nombre,
                   s.nombre  AS servicio_nombre
            FROM cita c
            JOIN cliente  cl ON cl.id = c.cliente_id
            JOIN barbero  b  ON b.id  = c.barbero_id
            JOIN servicio s  ON s.id  = c.servicio_id
            WHERE c.cliente_id = ?
            ORDER BY c.fecha_hora DESC
            """;
        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, clienteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapearConNombres(rs));
            }
        }
        return lista;
    }

    // ── CANCELAR (cambia estado, no elimina) ─────────────────────────
    public void cancelar(int id) throws SQLException {
        String sql = "UPDATE cita SET estado = 'CANCELADA' WHERE id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // ── ELIMINAR ─────────────────────────────────────────────────────
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM cita WHERE id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // ── VALIDACIÓN DE CONFLICTO DE HORARIO ───────────────────────────
    /**
     * Verifica si el barbero ya tiene una cita activa (no cancelada) en el
     * mismo instante de fecha_hora.
     *
     * @param barberoId  ID del barbero
     * @param fechaHora  Fecha y hora propuesta
     * @param excluirId  ID de la cita que se está editando (0 si es nueva)
     * @return true si existe conflicto
     */
    public boolean existeConflicto(int barberoId, LocalDateTime fechaHora, int excluirId)
            throws SQLException {

        String sql = """
            SELECT COUNT(*) FROM cita
            WHERE barbero_id = ?
              AND fecha_hora = ?
              AND estado     <> 'CANCELADA'
              AND id         <> ?
            """;

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt      (1, barberoId);
            ps.setTimestamp(2, Timestamp.valueOf(fechaHora));
            ps.setInt      (3, excluirId);

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    // ── HELPER: mapear ResultSet con JOIN ────────────────────────────
    private Cita mapearConNombres(ResultSet rs) throws SQLException {
        Cita c = new Cita(
                rs.getInt      ("id"),
                rs.getInt      ("cliente_id"),
                rs.getInt      ("barbero_id"),
                rs.getInt      ("servicio_id"),
                rs.getTimestamp("fecha_hora").toLocalDateTime(),
                rs.getString   ("estado")
        );
        c.setClienteNombre (rs.getString("cliente_nombre"));
        c.setBarberoNombre (rs.getString("barbero_nombre"));
        c.setServicioNombre(rs.getString("servicio_nombre"));
        return c;
    }
}