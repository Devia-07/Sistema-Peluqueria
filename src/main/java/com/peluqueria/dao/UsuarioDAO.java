package com.peluqueria.dao;

import com.peluqueria.model.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // ── LOGIN ─────────────────────────────────────────────────────────
    public Usuario login(String username, String password) throws SQLException {
        String sql = "SELECT id, username, password, rol, activo FROM usuario " +
                "WHERE username = ? AND password = ? AND activo = TRUE";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        }
        return null; // credenciales incorrectas
    }

    // ── REGISTRAR CLIENTE ─────────────────────────────────────────────
    public boolean existeUsername(String username) throws SQLException {
        String sql = "SELECT COUNT(*) FROM usuario WHERE username = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    // ── INSERTAR y retornar ID generado ───────────────────────────────
    public int insertar(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuario (username, password, rol, activo) " +
                "VALUES (?, ?, ?, TRUE) RETURNING id";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getRol());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    // ── BUSCAR POR ID ─────────────────────────────────────────────────
    public Usuario buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, username, password, rol, activo FROM usuario WHERE id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        }
        return null;
    }

    // ── LISTAR TODOS ──────────────────────────────────────────────────
    public List<Usuario> listarTodos() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id, username, password, rol, activo FROM usuario ORDER BY rol, username";

        try (Connection con = ConexionBD.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {

            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    // ── HELPER ────────────────────────────────────────────────────────
    private Usuario mapear(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt    ("id"),
                rs.getString ("username"),
                rs.getString ("password"),
                rs.getString ("rol"),
                rs.getBoolean("activo")
        );
    }
}