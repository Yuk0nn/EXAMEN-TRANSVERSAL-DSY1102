package cl.duoc.demaciahmangastore.controller;

import cl.duoc.demaciahmangastore.dao.EditorialDAO;
import cl.duoc.demaciahmangastore.dao.EditorialMySQLDAO;
import cl.duoc.demaciahmangastore.dao.LibroDAO;
import cl.duoc.demaciahmangastore.dao.LibroMySQLDAO;
import cl.duoc.demaciahmangastore.dao.PersistenciaException;
import cl.duoc.demaciahmangastore.model.Comic;
import cl.duoc.demaciahmangastore.model.Editorial;
import cl.duoc.demaciahmangastore.model.EstadoLibro;
import cl.duoc.demaciahmangastore.model.Libro;
import cl.duoc.demaciahmangastore.model.Manga;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Locale;


public class MainController {

    private final LibroDAO libroDAO = new LibroMySQLDAO();
    private final EditorialDAO editorialDAO = new EditorialMySQLDAO();

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");


    private static final int MAX_LIBROS_POR_EDITORIAL = 12;

    private static final int MAX_MANGAS = 15;
    private static final int MAX_COMICS = 10;


    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtAutor;
    @FXML private TextField txtPaginas;
    @FXML private TextField txtTomo;
    @FXML private ComboBox<Editorial> cbEditorial;
    @FXML private ComboBox<EstadoLibro> cbEstado;

    @FXML private VBox boxManga;
    @FXML private ComboBox<String> cbDemografia;
    @FXML private ComboBox<String> cbGenero;

    @FXML private VBox boxComic;
    @FXML private ComboBox<String> cbFranquicia;
    @FXML private ComboBox<String> cbTipoEdicion;

    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelar;


    @FXML private TextField txtRutEditorial;
    @FXML private TextField txtNombreEditorial;
    @FXML private TextField txtTelefonoEditorial;
    @FXML private TextField txtCorreoEditorial;


    @FXML private TableView<Libro> tabla;
    @FXML private TableColumn<Libro, Integer> colId;
    @FXML private TableColumn<Libro, String> colTipo;
    @FXML private TableColumn<Libro, String> colCodigo;
    @FXML private TableColumn<Libro, String> colTitulo;
    @FXML private TableColumn<Libro, String> colAutor;
    @FXML private TableColumn<Libro, Integer> colTomo;
    @FXML private TableColumn<Libro, String> colEditorial;
    @FXML private TableColumn<Libro, String> colEstado;
    @FXML private TableColumn<Libro, String> colPrecio;

    @FXML private Label lblValorTotal;
    @FXML private Label lblDisponibles;
    @FXML private Label lblMensaje;


    private Libro enEdicion;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(Manga.TIPO, Comic.TIPO));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());

        cbDemografia.setItems(FXCollections.observableArrayList(Manga.DEMOGRAFIAS));
        cbGenero.setItems(FXCollections.observableArrayList(Manga.GENEROS));
        cbFranquicia.setItems(FXCollections.observableArrayList(Comic.FRANQUICIAS));
        cbTipoEdicion.setItems(FXCollections.observableArrayList(Comic.TIPOS_EDICION));
        cbEstado.setItems(FXCollections.observableArrayList(EstadoLibro.values()));

        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colAutor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAutor()));
        colTomo.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getTomo()));
        colEditorial.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getEditorial().getNombre()));
        colEstado.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getEstado().toString()));
        colPrecio.setCellValueFactory(c ->
                new SimpleStringProperty(formatearPrecio(c.getValue().calcularPrecio())));
        tabla.setPlaceholder(new Label("No hay libros para mostrar."));

        limpiarFormulario();
        cargarEditoriales();
        cargarTabla();
        if (!tabla.getItems().isEmpty()) {
            mostrarInfo(tabla.getItems().size() + " libro(s) cargado(s).");
        }
    }


    @FXML
    private void onRegistrar() {
        Libro libro;
        try {
            libro = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            validarReglas(libro);
            if (enEdicion == null) {
                libroDAO.insertar(libro);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(libro) + " registrado correctamente.");
            } else {
                libro.setId(enEdicion.getId());
                libro.setEstado(enEdicion.getEstado());
                libroDAO.actualizar(libro);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(libro) + " actualizado correctamente.");
            }
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        } catch (PersistenciaException e) {
            mostrarError("Error al guardar la información: " + e.getMessage());
        }
    }


    @FXML
    private void onEditar() {
        Libro seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un libro de la tabla para editar.");
            return;
        }
        enEdicion = seleccionado;
        cbTipo.setValue(seleccionado.getTipo());
        cbTipo.setDisable(true);
        txtCodigo.setText(seleccionado.getCodigo());
        txtCodigo.setDisable(true);
        txtTitulo.setText(seleccionado.getTitulo());
        txtAutor.setText(seleccionado.getAutor());
        txtPaginas.setText(String.valueOf(seleccionado.getPaginas()));
        txtTomo.setText(String.valueOf(seleccionado.getTomo()));
        seleccionarEditorial(seleccionado.getEditorial());
        cbEstado.setValue(seleccionado.getEstado());

        if (seleccionado instanceof Manga manga) {
            cbDemografia.setValue(manga.getDemografia());
            cbGenero.setValue(manga.getGenero());
        } else if (seleccionado instanceof Comic comic) {
            cbFranquicia.setValue(comic.getFranquicia());
            cbTipoEdicion.setValue(comic.getTipoEdicion());
        }
        btnRegistrar.setText("Guardar cambios");
        btnCancelar.setDisable(false);
        txtTitulo.requestFocus();
        mostrarInfo("Editando " + describir(seleccionado)
                + ". Modifica los datos y presiona Guardar cambios.");
    }


    @FXML
    private void onCancelar() {
        limpiarFormulario();
        mostrarInfo("Edición cancelada.");
    }


    @FXML
    private void onEliminar() {
        Libro seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un libro de la tabla para eliminar.");
            return;
        }
        try {
            libroDAO.eliminar(seleccionado.getId());
        } catch (PersistenciaException e) {
            mostrarError("Error al eliminar la información: " + e.getMessage());
            return;
        }
        if (enEdicion != null && enEdicion.getId() == seleccionado.getId()) {
            limpiarFormulario();
        }
        cargarTabla();
        mostrarExito(describir(seleccionado) + " eliminado correctamente.");
    }


    @FXML
    private void onAvanzarEstado() {
        Libro seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un libro de la tabla para avanzar su estado.");
            return;
        }
        EstadoLibro siguiente = seleccionado.getEstado().siguiente();
        if (siguiente == null) {
            mostrarError(describir(seleccionado) + " ya está en el estado final (Vendido).");
            return;
        }
        try {
            seleccionado.setEstado(siguiente);
            libroDAO.actualizar(seleccionado);
            cargarTabla();
            mostrarExito(describir(seleccionado) + " pasó al estado «" + siguiente + "».");
        } catch (PersistenciaException e) {
            cargarTabla(); // vuelve a leer para descartar el cambio que no se guardó
            mostrarError("Error al guardar la información: " + e.getMessage());
        }
    }


    @FXML
    private void onGenerarEtiqueta() {
        Libro seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un libro de la tabla para generar su etiqueta.");
            return;
        }
        mostrarInfo(seleccionado.generarEtiqueta());
    }



    @FXML
    private void onRegistrarEditorial() {
        Editorial editorial;
        try {
            editorial = new Editorial(
                    txtRutEditorial.getText(),
                    txtNombreEditorial.getText(),
                    txtTelefonoEditorial.getText(),
                    txtCorreoEditorial.getText());
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            editorialDAO.insertar(editorial);
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
            return;
        }
        cargarEditoriales();
        txtRutEditorial.clear();
        txtNombreEditorial.clear();
        txtTelefonoEditorial.clear();
        txtCorreoEditorial.clear();
        mostrarExito("Editorial " + editorial.getNombre() + " registrada correctamente.");
    }


    private void validarReglas(Libro nuevo) {
        int idActual = (enEdicion != null) ? enEdicion.getId() : -1;
        List<Libro> otros = libroDAO.obtenerTodas().stream()
                .filter(l -> l.getId() != idActual)
                .toList();


        boolean codigoRepetido = otros.stream()
                .anyMatch(l -> l.getCodigo().equalsIgnoreCase(nuevo.getCodigo()));
        if (codigoRepetido) {
            throw new IllegalArgumentException("Código: " + nuevo.getCodigo() + " ya está registrado.");
        }


        long deLaEditorial = otros.stream()
                .filter(l -> l.getEditorial().equals(nuevo.getEditorial()))
                .count();
        if (deLaEditorial >= MAX_LIBROS_POR_EDITORIAL) {
            throw new IllegalArgumentException("La editorial " + nuevo.getEditorial().getNombre()
                    + " ya tiene " + MAX_LIBROS_POR_EDITORIAL + " libros asociados (máximo permitido).");
        }


        EstadoLibro estadoNuevo = (enEdicion != null) ? enEdicion.getEstado() : EstadoLibro.SOLICITADO;
        if (estadoNuevo != EstadoLibro.VENDIDO) {
            long delMismoTipo = otros.stream()
                    .filter(l -> l.getTipo().equals(nuevo.getTipo()))
                    .filter(l -> l.getEstado() != EstadoLibro.VENDIDO)
                    .count();
            if (nuevo instanceof Manga && delMismoTipo >= MAX_MANGAS) {
                throw new IllegalArgumentException("Se alcanzó la capacidad máxima de " + MAX_MANGAS
                        + " mangas en inventario (sin contar los vendidos).");
            }
            if (nuevo instanceof Comic && delMismoTipo >= MAX_COMICS) {
                throw new IllegalArgumentException("Se alcanzó la capacidad máxima de " + MAX_COMICS
                        + " cómics en inventario (sin contar los vendidos).");
            }
        }
    }

    private void cargarTabla() {
        try {
            tabla.setItems(FXCollections.observableArrayList(libroDAO.obtenerTodas()));
        } catch (PersistenciaException e) {
            tabla.getItems().clear();
            mostrarError("Error al leer la información: " + e.getMessage());
        }
        actualizarResumen();
    }


    private void cargarEditoriales() {
        Editorial seleccionada = cbEditorial.getValue();
        try {
            cbEditorial.setItems(FXCollections.observableArrayList(editorialDAO.obtenerTodas()));
        } catch (PersistenciaException e) {
            cbEditorial.getItems().clear();
            mostrarError("Error al leer las editoriales: " + e.getMessage());
        }
        if (seleccionada != null) {
            seleccionarEditorial(seleccionada);
        }
    }

    private void seleccionarEditorial(Editorial editorial) {
        for (Editorial e : cbEditorial.getItems()) {
            if (e.equals(editorial)) {
                cbEditorial.setValue(e);
                return;
            }
        }
        cbEditorial.setValue(null);
    }

    private void actualizarResumen() {
        double total = 0;
        long disponibles = 0;
        for (Libro libro : tabla.getItems()) {
            if (libro.getEstado() != EstadoLibro.VENDIDO) {
                total += libro.calcularPrecio();
            }
            if (libro.estaDisponibleParaVenta()) {
                disponibles++;
            }
        }
        lblValorTotal.setText("Valor total del inventario: " + formatearPrecio(total));
        lblDisponibles.setText("Disponibles para venta: " + disponibles);
    }

    private Libro crearDesdeFormulario() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo: debe seleccionar Manga o Cómic.");
        }
        String codigo = txtCodigo.getText();
        String titulo = txtTitulo.getText();
        String autor = txtAutor.getText();
        int paginas = leerEntero(txtPaginas.getText(),
                "Páginas: debe ser un número entero entre " + Libro.MIN_PAGINAS + " y " + Libro.MAX_PAGINAS + ".");
        int tomo = leerEntero(txtTomo.getText(),
                "Número de tomo: debe ser un número entero entre " + Libro.MIN_TOMO + " y " + Libro.MAX_TOMO + ".");
        Editorial editorial = cbEditorial.getValue();

        if (Manga.TIPO.equals(tipo)) {
            return new Manga(codigo, titulo, autor, paginas, tomo, editorial,
                    cbDemografia.getValue(), cbGenero.getValue());
        }
        return new Comic(codigo, titulo, autor, paginas, tomo, editorial,
                cbFranquicia.getValue(), cbTipoEdicion.getValue());
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }


    private void actualizarCamposPorTipo() {
        boolean esManga = Manga.TIPO.equals(cbTipo.getValue());
        boolean esComic = Comic.TIPO.equals(cbTipo.getValue());
        boxManga.setVisible(esManga);
        boxManga.setManaged(esManga);
        boxComic.setVisible(esComic);
        boxComic.setManaged(esComic);
    }


    private void limpiarFormulario() {
        enEdicion = null;
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtCodigo.setDisable(false);
        txtCodigo.clear();
        txtTitulo.clear();
        txtAutor.clear();
        txtPaginas.clear();
        txtTomo.clear();
        cbEditorial.setValue(null);
        cbEstado.setValue(EstadoLibro.SOLICITADO);
        cbDemografia.setValue(null);
        cbGenero.setValue(null);
        cbFranquicia.setValue(null);
        cbTipoEdicion.setValue(null);
        btnRegistrar.setText("Registrar libro");
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
        tabla.getSelectionModel().clearSelection();
    }


    private String describir(Libro libro) {
        return libro.getCodigo() + " (" + libro.getTipo() + ")";
    }

    private String formatearPrecio(double precio) {
        return String.format(LOCALE_CL, "$%,.0f", precio);
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "#eef3f8", "#a8c1d9", "#1f3a56");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#fbeeee", "#e0a3a3", "#8a1f1f");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }
}
