package cl.duoc.demaciahmangastore.dao;

import cl.duoc.demaciahmangastore.model.Libro;

import java.util.List;

public interface LibroDAO {

    List<Libro> obtenerTodas();


    void insertar(Libro libro);


    void actualizar(Libro libro);


    void eliminar(int id);
}
