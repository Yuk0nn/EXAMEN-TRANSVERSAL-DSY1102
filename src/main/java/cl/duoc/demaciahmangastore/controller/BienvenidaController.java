package cl.duoc.demaciahmangastore.controller;

import cl.duoc.demaciahmangastore.App;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class BienvenidaController {

    @FXML private Button btnIngresar;

    @FXML
    private void onIngresar() {
        App.mostrarVista(btnIngresar, App.VISTA_INVENTARIO);
    }
}
