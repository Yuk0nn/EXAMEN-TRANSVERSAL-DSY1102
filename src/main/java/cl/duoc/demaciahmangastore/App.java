package cl.duoc.demaciahmangastore;

import cl.duoc.demaciahmangastore.controller.InventarioController;
import cl.duoc.demaciahmangastore.dao.EditorialMySQLDAO;
import cl.duoc.demaciahmangastore.dao.LibroMySQLDAO;
import cl.duoc.demaciahmangastore.repository.EditorialRepository;
import cl.duoc.demaciahmangastore.repository.LibroRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {

    public static final String VISTA_BIENVENIDA = "/cl/duoc/demaciahmangastore/view/bienvenida-view.fxml";
    public static final String VISTA_INVENTARIO = "/cl/duoc/demaciahmangastore/view/inventario-view.fxml";


    private static final LibroRepository LIBROS = new LibroRepository(new LibroMySQLDAO());
    private static final EditorialRepository EDITORIALES = new EditorialRepository(new EditorialMySQLDAO());

    @Override
    public void start(Stage stage) {
        stage.setTitle("Demaciah Manga Store");
        stage.setScene(new Scene(cargarVista(VISTA_BIENVENIDA)));
        stage.show();
    }


    public static void mostrarVista(Node origen, String rutaVista) {
        origen.getScene().setRoot(cargarVista(rutaVista));
    }

    private static Parent cargarVista(String rutaVista) {
        URL vista = App.class.getResource(rutaVista);
        if (vista == null) {
            throw new IllegalStateException("No se encontró la vista: " + rutaVista);
        }
        FXMLLoader loader = new FXMLLoader(vista);
        loader.setControllerFactory(App::crearControlador);
        try {
            return loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("No fue posible cargar la vista: " + rutaVista, e);
        }
    }

    private static Object crearControlador(Class<?> tipo) {
        try {
            if (tipo == InventarioController.class) {
                return new InventarioController(LIBROS, EDITORIALES);
            }
            return tipo.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("No fue posible crear el controlador " + tipo.getName(), e);
        }
    }
}
