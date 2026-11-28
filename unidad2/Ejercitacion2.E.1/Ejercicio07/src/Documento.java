import java.util.*;

public class Documento {
    private final String nombre;
    private final String autor;

    public Documento(String nombre, String autor) {
        this.nombre = nombre;
        this.autor = autor;
    }

    public String nombre() {
        return nombre;
    }

    public String autor() {
        return autor;
    }

    @Override
    public String toString() {
        return "Documento[nombre=" + nombre + ", autor=" + autor + "]";
    }
}
