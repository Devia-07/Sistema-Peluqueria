package com.peluqueria.dao;

import com.peluqueria.model.Servicio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicioDAO {

    public List<Servicio> listarTodos() throws SQLException {
        List<Servicio> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, precio, duracion FROM servicio ORDER BY nombre";

        try (Connection con = ConexionBD.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {

            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    public Servicio buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, precio, duracion FROM servicio WHERE id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        }
        return null;
    }

    public void insertar(Servicio s) throws SQLException {
        String sql = "INSERT INTO servicio (nombre, precio, duracion) VALUES (?, ?, ?)";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getNombre());
            ps.setDouble(2, s.getPrecio());
            ps.setInt   (3, s.getDuracion());
            ps.executeUpdate();
        }
    }

    public void actualizar(Servicio s) throws SQLException {
        String sql = "UPDATE servicio SET nombre = ?, precio = ?, duracion = ? WHERE id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getNombre());
            ps.setDouble(2, s.getPrecio());
            ps.setInt   (3, s.getDuracion());
            ps.setInt   (4, s.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM servicio WHERE id = ?";

        try (Connection con  = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Servicio mapear(ResultSet rs) throws SQLException {
        return new Servicio(
                rs.getInt   ("id"),
                rs.getString("nombre"),
                rs.getDouble("precio"),
                rs.getInt   ("duracion")
        );
    }
}
