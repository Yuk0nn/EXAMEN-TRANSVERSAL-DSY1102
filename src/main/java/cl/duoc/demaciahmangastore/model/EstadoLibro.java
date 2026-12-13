package cl.duoc.demaciahmangastore.model;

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
    public int getId() {
        return id;
    }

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
