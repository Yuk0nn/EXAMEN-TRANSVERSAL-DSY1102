package cl.duoc.demaciahmangastore.model;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Editorial que suministra libros a la tienda. Una editorial puede tener
 * varios libros asociados; cada libro pertenece a una sola editorial.
 * <p>
 * El RUT identifica a la editorial. Se guarda sin puntos y con guion
 * (por ejemplo, 76123450-1).
 */
public class Editorial {

    private static final Pattern FORMATO_RUT = Pattern.compile("^\\d{7,8}-[\\dK]$");
    private static final Pattern FORMATO_TELEFONO = Pattern.compile("^\\d{9}$");
    private static final Pattern FORMATO_CORREO = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final int MAX_NOMBRE = 100;

    private final String rut;
    private final String nombre;
    private final String telefono;
    private final String correo;

    /**
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public Editorial(String rut, String nombre, String telefono, String correo) {
        this.rut = validarRut(rut);
        this.nombre = validarNombre(nombre);
        this.telefono = validarTelefono(telefono);
        this.correo = validarCorreo(correo);
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    private static String validarRut(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("RUT: es obligatorio.");
        }
        String rut = texto.trim().replace(".", "").toUpperCase();
        if (!FORMATO_RUT.matcher(rut).matches()) {
            throw new IllegalArgumentException(
                    "RUT: debe escribirse con guion y dígito verificador (por ejemplo, 12345678-5).");
        }
        String cuerpo = rut.substring(0, rut.length() - 2);
        char digito = rut.charAt(rut.length() - 1);
        if (calcularDigitoVerificador(cuerpo) != digito) {
            throw new IllegalArgumentException("RUT: el dígito verificador no corresponde.");
        }
        return rut;
    }

    /** Calcula el dígito verificador de un RUT con el método del módulo 11. */
    private static char calcularDigitoVerificador(String cuerpo) {
        int suma = 0;
        int multiplicador = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * multiplicador;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }
        int resto = 11 - (suma % 11);
        if (resto == 11) {
            return '0';
        }
        if (resto == 10) {
            return 'K';
        }
        return (char) ('0' + resto);
    }

    private static String validarNombre(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre de la editorial: es obligatorio.");
        }
        String nombre = texto.trim();
        if (nombre.length() > MAX_NOMBRE) {
            throw new IllegalArgumentException(
                    "Nombre de la editorial: no puede superar los " + MAX_NOMBRE + " caracteres.");
        }
        return nombre;
    }

    private static String validarTelefono(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Teléfono: es obligatorio.");
        }
        String telefono = texto.trim();
        if (!FORMATO_TELEFONO.matcher(telefono).matches()) {
            throw new IllegalArgumentException("Teléfono: debe tener exactamente 9 dígitos.");
        }
        return telefono;
    }

    private static String validarCorreo(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Correo electrónico: es obligatorio.");
        }
        String correo = texto.trim();
        if (!FORMATO_CORREO.matcher(correo).matches()) {
            throw new IllegalArgumentException(
                    "Correo electrónico: formato inválido (por ejemplo, contacto@editorial.cl).");
        }
        return correo;
    }

    /** Dos editoriales son la misma si tienen el mismo RUT. */
    @Override
    public boolean equals(Object otro) {
        return otro instanceof Editorial editorial && rut.equals(editorial.rut);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rut);
    }

    /** Texto que muestra la lista desplegable de editoriales. */
    @Override
    public String toString() {
        return nombre;
    }
}
