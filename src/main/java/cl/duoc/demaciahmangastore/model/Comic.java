package cl.duoc.demaciahmangastore.model;

import java.util.List;

public class Comic extends Libro {

    public static final String TIPO = "Cómic";
    public static final List<String> FRANQUICIAS = List.of("DC", "Marvel", "Image", "Dark Horse");
    public static final List<String> TIPOS_EDICION = List.of("Estándar", "Coleccionista", "Limitada");

    private String franquicia;
    private String tipoEdicion;

    public Comic(String codigo, String titulo, String autor, int paginas, int tomo, Editorial editorial,
                 String franquicia, String tipoEdicion) {
        super(codigo, titulo, autor, paginas, tomo, editorial);
        setFranquicia(franquicia);
        setTipoEdicion(tipoEdicion);
    }

    @Override
    protected String getPrefijoCodigo() {
        return "CMC";
    }

    public String getFranquicia() {
        return franquicia;
    }

    public void setFranquicia(String franquicia) {
        if (franquicia == null || !FRANQUICIAS.contains(franquicia)) {
            throw new IllegalArgumentException("Franquicia: debe ser DC, Marvel, Image o Dark Horse.");
        }
        this.franquicia = franquicia;
    }

    public String getTipoEdicion() {
        return tipoEdicion;
    }

    public void setTipoEdicion(String tipoEdicion) {
        if (tipoEdicion == null || !TIPOS_EDICION.contains(tipoEdicion)) {
            throw new IllegalArgumentException("Tipo de edición: debe ser Estándar, Coleccionista o Limitada.");
        }
        this.tipoEdicion = tipoEdicion;
    }

    @Override
    public double calcularPrecio() {
        double base = switch (franquicia) {
            case "DC" -> 9000;
            case "Marvel" -> 10000;
            case "Image", "Dark Horse" -> 9500;
            default -> throw new IllegalStateException("Franquicia desconocida: " + franquicia);
        };
        double factor = switch (tipoEdicion) {
            case "Estándar" -> 1.0;
            case "Coleccionista" -> 1.5;
            case "Limitada" -> 2.0;
            default -> throw new IllegalStateException("Tipo de edición desconocido: " + tipoEdicion);
        };
        return base * factor;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }
}
