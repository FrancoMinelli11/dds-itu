import java.util.*;

final class Catalogo {
    private static final Catalogo INSTANCIA = new Catalogo();
    private final Map<String,Libro> libros = new LinkedHashMap<>();
    private Catalogo() {
    }
    static Catalogo obtenerInstancia() {
        return INSTANCIA;
    }
    void agregar(Libro l) {
        if (l.codigo()==null || l.codigo().isBlank() || l.titulo()==null || l.titulo().isBlank() || l.autor()==null || l.ejemplares()<0 || libros.containsKey(l.codigo())) throw new IllegalArgumentException("Libro invalido o duplicado");
        libros.put(l.codigo(),l);
    }
    void actualizar(String codigo, int cantidad) {
        Libro l = libros.get(codigo);
        if (l==null || cantidad<0) throw new IllegalArgumentException();
        libros.put(codigo,new Libro(codigo,l.titulo(),l.autor(),cantidad));
    }
    List<Libro> buscar(String texto) {
        String q = texto.toLowerCase(Locale.ROOT);
        return libros.values().stream().filter(l -> l.titulo().toLowerCase(Locale.ROOT).contains(q) || l.autor().toLowerCase(Locale.ROOT).contains(q)).toList();
    }
    List<Libro> todos() {
        return List.copyOf(libros.values());
    }
}
