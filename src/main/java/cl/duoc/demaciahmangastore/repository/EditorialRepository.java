package cl.duoc.demaciahmangastore.repository;

import cl.duoc.demaciahmangastore.dao.EditorialDAO;
import cl.duoc.demaciahmangastore.model.Editorial;

import java.util.ArrayList;
import java.util.List;

public class EditorialRepository {

    private final EditorialDAO dao;
    private final List<Editorial> editoriales = new ArrayList<>();

    public EditorialRepository(EditorialDAO dao) {
        this.dao = dao;
    }

    public List<Editorial> obtenerTodas() {
        List<Editorial> actuales = dao.obtenerTodas();
        editoriales.clear();
        editoriales.addAll(actuales);
        return new ArrayList<>(editoriales);
    }

    public void agregar(Editorial editorial) {
        dao.insertar(editorial);
        obtenerTodas();
    }
}
