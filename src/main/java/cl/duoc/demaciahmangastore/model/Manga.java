package cl.duoc.demaciahmangastore.model;

import java.util.List;

/**
 * Manga del inventario. Código con formato MNG-0000.
 * Precio de venta: base según la demografía más $8 por cada página.
 * (Shonen $5.500, Shojo $5.000, Seinen $7.000, Josei $6.500).
 */
public class Manga extends Libro {

    public static final String TIPO = "Manga";
    public static final List<String> DEMOGRAFIAS = List.of("Shonen", "Shojo", "Seinen", "Josei");
    public static final List<String> GENEROS = List.of("Romance", "Drama", "Peleas", "Deportes", "Fantasía");

    private static final double PRECIO_POR_PAGINA = 8;

    private String demografia;
    private String genero;

    /**
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public Manga(String codigo, String titulo, String autor, int paginas, int tomo, Editorial editorial,
                 String demografia, String genero) {
        super(codigo, titulo, autor, paginas, tomo, editorial);
        setDemografia(demografia);
        setGenero(genero);
    }

    @Override
    protected String getPrefijoCodigo() {
        return "MNG";
    }

    public String getDemografia() {
        return demografia;
    }

    public void setDemografia(String demografia) {
        if (demografia == null || !DEMOGRAFIAS.contains(demografia)) {
            throw new IllegalArgumentException("Demografía: debe ser Shonen, Shojo, Seinen o Josei.");
        }
        this.demografia = demografia;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero == null || !GENEROS.contains(genero)) {
            throw new IllegalArgumentException("Género: debe ser Romance, Drama, Peleas, Deportes o Fantasía.");
        }
        this.genero = genero;
    }

    @Override
    public double calcularPrecio() {
        double base = switch (demografia) {
            case "Shonen" -> 5500;
            case "Shojo" -> 5000;
            case "Seinen" -> 7000;
            case "Josei" -> 6500;
            default -> throw new IllegalStateException("Demografía desconocida: " + demografia);
        };
        return base + PRECIO_POR_PAGINA * getPaginas();
    }

    @Override
    public String getTipo() {
        return TIPO;
    }
}
