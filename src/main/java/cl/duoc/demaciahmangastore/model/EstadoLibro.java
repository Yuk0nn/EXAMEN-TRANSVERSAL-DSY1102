package cl.duoc.demaciahmangastore.model;

/**
 * Situación de un libro dentro del inventario, en el orden en que avanza:
 * Solicitado, En tránsito, En bodega y Vendido. Todo libro se registra como Solicitado.
 */
public enum EstadoLibro {

    SOLICITADO(1, "Solicitado"),
    EN_TRANSITO(2, "En tránsito"),
    EN_BODEGA(3, "En bodega"),
    VENDIDO(4, "Vendido");

    private final int id;
    private final String etiqueta;

    EstadoLibro(int id, String etiqueta) {
        this.id = id;
        this.etiqueta = etiqueta;
    }

    /** Identificador del estado en la tabla estado_libro. */
    public int getId() {
        return id;
    }

    /**
     * Siguiente estado del inventario.
     *
     * @return el estado que sigue, o null si este es el último (Vendido)
     */
    public EstadoLibro siguiente() {
        EstadoLibro[] todos = values();
        return ordinal() + 1 < todos.length ? todos[ordinal() + 1] : null;
    }

    public static EstadoLibro desdeId(int id) {
        for (EstadoLibro estado : values()) {
            if (estado.id == id) {
                return estado;
            }
        }
        throw new IllegalArgumentException("Estado desconocido: " + id);
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
