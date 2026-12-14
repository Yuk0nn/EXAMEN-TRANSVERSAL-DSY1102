package cl.duoc.demaciahmangastore.model;

import java.util.List;
import java.util.Locale;

public abstract class Libro implements IComercializable {

    public static final int MIN_TITULO = 3;
    public static final int MAX_TITULO = 100;
    public static final int MIN_AUTOR = 2;
    public static final int MAX_AUTOR = 50;
    public static final int MIN_PAGINAS = 100;
    public static final int MAX_PAGINAS = 600;
    public static final int MIN_TOMO = 1;
    public static final int MAX_TOMO = 100;

    public static final List<String> ESTADOS = List.of("Solicitado", "En tránsito", "En bodega", "Vendido");
    public static final String ESTADO_INICIAL = "Solicitado";
    public static final String ESTADO_EN_BODEGA = "En bodega";
    public static final String ESTADO_VENDIDO = "Vendido";

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    private int id;
    private final String codigo;
    private String titulo;
    private String autor;
    private int paginas;
    private int tomo;
    private String estado = ESTADO_INICIAL;
    private Editorial editorial;

    protected Libro(String codigo, String titulo, String autor, int paginas, int tomo, Editorial editorial) {
        this.codigo = validarCodigo(codigo);
        setTitulo(titulo);
        setAutor(autor);
        setPaginas(paginas);
        setTomo(tomo);
        setEditorial(editorial);
    }


    protected abstract String getPrefijoCodigo();

    public abstract double calcularPrecio();

    public abstract String getTipo();

    private String validarCodigo(String texto) {
        String prefijo = getPrefijoCodigo();
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Código: es obligatorio.");
        }
        String codigo = texto.trim();
        if (!codigo.matches(prefijo + "-\\d{4}")) {
            throw new IllegalArgumentException("Código: debe tener el formato " + prefijo
                    + "-0001 (las letras " + prefijo + ", un guion y cuatro dígitos).");
        }
        return codigo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título: es obligatorio.");
        }
        String limpio = titulo.trim();
        if (limpio.length() < MIN_TITULO || limpio.length() > MAX_TITULO) {
            throw new IllegalArgumentException("Título: debe tener entre " + MIN_TITULO
                    + " y " + MAX_TITULO + " caracteres.");
        }
        this.titulo = limpio;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("Autor: es obligatorio.");
        }
        String limpio = autor.trim();
        if (limpio.length() < MIN_AUTOR || limpio.length() > MAX_AUTOR) {
            throw new IllegalArgumentException("Autor: debe tener entre " + MIN_AUTOR
                    + " y " + MAX_AUTOR + " caracteres.");
        }
        this.autor = limpio;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if (paginas < MIN_PAGINAS || paginas > MAX_PAGINAS) {
            throw new IllegalArgumentException("Páginas: debe ser un número entero entre "
                    + MIN_PAGINAS + " y " + MAX_PAGINAS + ".");
        }
        this.paginas = paginas;
    }

    public int getTomo() {
        return tomo;
    }

    public void setTomo(int tomo) {
        if (tomo < MIN_TOMO || tomo > MAX_TOMO) {
            throw new IllegalArgumentException("Número de tomo: debe ser un número entero entre "
                    + MIN_TOMO + " y " + MAX_TOMO + ".");
        }
        this.tomo = tomo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || !ESTADOS.contains(estado)) {
            throw new IllegalArgumentException("Estado: debe ser Solicitado, En tránsito, En bodega o Vendido.");
        }
        this.estado = estado;
    }

    /** Devuelve el estado que sigue en el flujo del libro, o null si ya está en el estado final. */
    public String siguienteEstado() {
        int posicion = ESTADOS.indexOf(estado);
        return posicion + 1 < ESTADOS.size() ? ESTADOS.get(posicion + 1) : null;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial editorial) {
        if (editorial == null) {
            throw new IllegalArgumentException("Editorial: debe seleccionar una editorial.");
        }
        this.editorial = editorial;
    }

    @Override
    public boolean estaDisponibleParaVenta() {
        return ESTADO_EN_BODEGA.equals(estado);
    }

    @Override
    public String generarEtiqueta() {
        return String.format(LOCALE_CL, "%s | %s | $%,.0f", codigo, titulo, calcularPrecio());
    }

    @Override
    public String toString() {
        return "Código: " + codigo + " | Título: " + titulo;
    }
}
