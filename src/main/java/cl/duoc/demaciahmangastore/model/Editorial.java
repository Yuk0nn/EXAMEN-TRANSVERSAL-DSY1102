package cl.duoc.demaciahmangastore.model;

import java.util.Objects;
import java.util.regex.Pattern;

public class Editorial {

    private static final Pattern FORMATO_RUT = Pattern.compile("^\\d{7,8}-[\\dK]$");
    private static final Pattern FORMATO_TELEFONO = Pattern.compile("^\\d{9}$");
    private static final Pattern FORMATO_CORREO = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final int MAX_NOMBRE = 100;

    private final String rut;
    private final String nombre;
    private final String telefono;
    private final String correo;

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
        return rut;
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

    @Override
    public boolean equals(Object otro) {
        return otro instanceof Editorial editorial && rut.equals(editorial.rut);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rut);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
