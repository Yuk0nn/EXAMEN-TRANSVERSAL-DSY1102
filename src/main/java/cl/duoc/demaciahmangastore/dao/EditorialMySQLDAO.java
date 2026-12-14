package cl.duoc.demaciahmangastore.dao;

import cl.duoc.demaciahmangastore.conexion.ConexionDMS;
import cl.duoc.demaciahmangastore.model.Editorial;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de {@link EditorialDAO} sobre la tabla editorial de MySQL.
 */
public class EditorialMySQLDAO implements EditorialDAO {

    @Override
    public List<Editorial> obtenerTodas() {
        List<Editorial> editoriales = new ArrayList<>();
        String sql = "SELECT rut, nombre, telefono, correo FROM editorial ORDER BY nombre";
        try (Connection con = ConexionDMS.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                editoriales.add(new Editorial(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo")));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible obtener las editoriales desde la base de datos.", e);
        }
        return editoriales;
    }

    @Override
    public void insertar(Editorial editorial) {
        String sql = "INSERT INTO editorial (rut, nombre, telefono, correo) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionDMS.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, editorial.getRut());
            ps.setString(2, editorial.getNombre());
            ps.setString(3, editorial.getTelefono());
            ps.setString(4, editorial.getCorreo());
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new PersistenciaException("Ya existe una editorial con el RUT " + editorial.getRut() + ".", e);
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible guardar la editorial en la base de datos.", e);
        }
    }
}
