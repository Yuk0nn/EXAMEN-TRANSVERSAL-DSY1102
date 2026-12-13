package cl.duoc.demaciahmangastore.dao;

import cl.duoc.demaciahmangastore.model.Editorial;

import java.util.List;

public interface EditorialDAO {

    List<Editorial> obtenerTodas();


    void insertar(Editorial editorial);
}
