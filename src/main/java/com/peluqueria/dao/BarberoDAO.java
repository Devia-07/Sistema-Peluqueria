package com.peluqueria.dao;

import com.peluqueria.model.Barbero;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarberoDAO {

    public List<Barbero> listarTodos() throws SQLException {
        List<Barbero> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, especialidad, usuario_id FROM barbero ORDER BY nombre";

        try (Connection con = ConexionBD.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {

            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    public Barbero buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, especialidad, usuario_id FROM barbero WHERE id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        }
        return null;
    }

    public Barbero buscarPorUsuarioId(int usuarioId) throws SQLException {
        String sql = "SELECT id, nombre, especialidad, usuario_id FROM barbero WHERE usuario_id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        }
        return null;
    }

    public void insertar(Barbero b) throws SQLException {
        String sql = "INSERT INTO barbero (nombre, especialidad, usuario_id) VALUES (?, ?, ?)";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, b.getNombre());
            ps.setString(2, b.getEspecialidad());
            if (b.getUsuarioId() > 0) ps.setInt(3, b.getUsuarioId());
            else ps.setNull(3, Types.INTEGER);
            ps.executeUpdate();
        }
    }

    public void actualizar(Barbero b) throws SQLException {
        String sql = "UPDATE barbero SET nombre = ?, especialidad = ? WHERE id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, b.getNombre());
            ps.setString(2, b.getEspecialidad());
            ps.setInt   (3, b.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM barbero WHERE id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Barbero mapear(ResultSet rs) throws SQLException {
        Barbero b = new Barbero(
                rs.getInt   ("id"),
                rs.getString("nombre"),
                rs.getString("especialidad")
        );
        b.setUsuarioId(rs.getInt("usuario_id"));
        return b;
    }
}