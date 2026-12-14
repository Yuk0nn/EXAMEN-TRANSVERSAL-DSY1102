package cl.duoc.demaciahmangastore.dao;

import cl.duoc.demaciahmangastore.conexion.ConexionDMS;
import cl.duoc.demaciahmangastore.model.Comic;
import cl.duoc.demaciahmangastore.model.Editorial;
import cl.duoc.demaciahmangastore.model.Libro;
import cl.duoc.demaciahmangastore.model.Manga;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;


public class LibroMySQLDAO implements LibroDAO {

    private static final int TIPO_MANGA = 1;
    private static final int TIPO_COMIC = 2;

    private static final String SQL_SELECT =
            "SELECT l.id, l.id_tipo, l.codigo, l.titulo, l.autor, l.paginas, l.tomo, l.id_estado, "
                    + "l.demografia, l.genero, l.franquicia, l.tipo_edicion, "
                    + "e.rut, e.nombre, e.telefono, e.correo "
                    + "FROM libro l JOIN editorial e ON e.rut = l.rut_editorial ORDER BY l.id";

    private static final String SQL_INSERT =
            "INSERT INTO libro (id_tipo, codigo, titulo, autor, paginas, tomo, id_estado, rut_editorial, "
                    + "demografia, genero, franquicia, tipo_edicion) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE libro SET id_tipo = ?, codigo = ?, titulo = ?, autor = ?, paginas = ?, tomo = ?, "
                    + "id_estado = ?, rut_editorial = ?, demografia = ?, genero = ?, franquicia = ?, "
                    + "tipo_edicion = ? WHERE id = ?";

    @Override
    public List<Libro> obtenerTodas() {
        List<Libro> libros = new ArrayList<>();
        try (Connection con = ConexionDMS.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_SELECT);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Editorial editorial = new Editorial(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"));

                Libro libro;
                if (rs.getInt("id_tipo") == TIPO_MANGA) {
                    libro = new Manga(
                            rs.getString("codigo"),
                            rs.getString("titulo"),
                            rs.getString("autor"),
                            rs.getInt("paginas"),
                            rs.getInt("tomo"),
                            editorial,
                            rs.getString("demografia"),
                            rs.getString("genero"));
                } else {
                    libro = new Comic(
                            rs.getString("codigo"),
                            rs.getString("titulo"),
                            rs.getString("autor"),
                            rs.getInt("paginas"),
                            rs.getInt("tomo"),
                            editorial,
                            rs.getString("franquicia"),
                            rs.getString("tipo_edicion"));
                }
                libro.setEstado(estadoDesdeId(rs.getInt("id_estado")));
                libro.setId(rs.getInt("id"));
                libros.add(libro);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible obtener los libros desde la base de datos.", e);
        }
        return libros;
    }

    @Override
    public void insertar(Libro libro) {
        try (Connection con = ConexionDMS.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_INSERT)) {
            asignarDatos(ps, libro);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new PersistenciaException("Ya existe un libro con el código " + libro.getCodigo() + ".", e);
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible guardar el libro en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(Libro libro) {
        try (Connection con = ConexionDMS.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_UPDATE)) {
            asignarDatos(ps, libro);
            ps.setInt(13, libro.getId());
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new PersistenciaException("Ya existe un libro con el código " + libro.getCodigo() + ".", e);
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible actualizar el libro en la base de datos.", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM libro WHERE id = ?";
        try (Connection con = ConexionDMS.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar el libro de la base de datos.", e);
        }
    }

    
    private String estadoDesdeId(int id) {
        if (id < 1 || id > Libro.ESTADOS.size()) {
            throw new PersistenciaException("Estado desconocido en la base de datos: " + id);
        }
        return Libro.ESTADOS.get(id - 1);
    }

    private int idDesdeEstado(String estado) {
        return Libro.ESTADOS.indexOf(estado) + 1;
    }

    private void asignarDatos(PreparedStatement ps, Libro libro) throws SQLException {
        ps.setString(2, libro.getCodigo());
        ps.setString(3, libro.getTitulo());
        ps.setString(4, libro.getAutor());
        ps.setInt(5, libro.getPaginas());
        ps.setInt(6, libro.getTomo());
        ps.setInt(7, idDesdeEstado(libro.getEstado()));
        ps.setString(8, libro.getEditorial().getRut());

        if (libro instanceof Manga manga) {
            ps.setInt(1, TIPO_MANGA);
            ps.setString(9, manga.getDemografia());
            ps.setString(10, manga.getGenero());
            ps.setNull(11, Types.VARCHAR);
            ps.setNull(12, Types.VARCHAR);
        } else if (libro instanceof Comic comic) {
            ps.setInt(1, TIPO_COMIC);
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.VARCHAR);
            ps.setString(11, comic.getFranquicia());
            ps.setString(12, comic.getTipoEdicion());
        } else {
            throw new PersistenciaException("Tipo de libro no soportado: " + libro.getTipo());
        }
    }
}
