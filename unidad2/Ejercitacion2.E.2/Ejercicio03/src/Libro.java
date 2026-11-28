import java.util.*;

public class Libro {
    private final String codigo;
    private final String titulo;
    private final String autor;
    private final int ejemplares;

    public Libro(String codigo, String titulo, String autor, int ejemplares) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = ejemplares;
    }

    public String codigo() {
        return codigo;
    }

    public String titulo() {
        return titulo;
    }

    public String autor() {
        return autor;
    }

    public int ejemplares() {
        return ejemplares;
    }

    @Override
    public String toString() {
        return "Libro[codigo=" + codigo + ", titulo=" + titulo + ", autor=" + autor + ", ejemplares=" + ejemplares + "]";
    }
}
