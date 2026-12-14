package cl.duoc.demaciahmangastore.repository;

import cl.duoc.demaciahmangastore.dao.LibroDAO;
import cl.duoc.demaciahmangastore.model.Editorial;
import cl.duoc.demaciahmangastore.model.Libro;

import java.util.ArrayList;
import java.util.List;


public class LibroRepository {

    private final LibroDAO dao;
    private final List<Libro> libros = new ArrayList<>();

    public LibroRepository(LibroDAO dao) {
        this.dao = dao;
    }


    public List<Libro> obtenerTodos() {
        List<Libro> actuales = dao.obtenerTodas();
        libros.clear();
        libros.addAll(actuales);
        return new ArrayList<>(libros);
    }

    public void agregar(Libro libro) {
        dao.insertar(libro);
        obtenerTodos();
    }

    public void actualizar(Libro libro) {
        dao.actualizar(libro);
        obtenerTodos();
    }

    public void eliminar(int id) {
        dao.eliminar(id);
        libros.removeIf(libro -> libro.getId() == id);
    }

    public boolean existeCodigo(String codigo, int idExcluido) {
        return libros.stream()
                .filter(libro -> libro.getId() != idExcluido)
                .anyMatch(libro -> libro.getCodigo().equalsIgnoreCase(codigo));
    }

    public long contarPorEditorial(Editorial editorial, int idExcluido) {
        return libros.stream()
                .filter(libro -> libro.getId() != idExcluido)
                .filter(libro -> libro.getEditorial().equals(editorial))
                .count();
    }


    public long contarEnInventarioPorTipo(String tipo, int idExcluido) {
        return libros.stream()
                .filter(libro -> libro.getId() != idExcluido)
                .filter(libro -> libro.getTipo().equals(tipo))
                .filter(libro -> !Libro.ESTADO_VENDIDO.equals(libro.getEstado()))
                .count();
    }

    public double calcularValorInventario() {
        return libros.stream()
                .filter(libro -> !Libro.ESTADO_VENDIDO.equals(libro.getEstado()))
                .mapToDouble(Libro::calcularPrecio)
                .sum();
    }

    public long contarDisponiblesParaVenta() {
        return libros.stream().filter(Libro::estaDisponibleParaVenta).count();
    }
}
