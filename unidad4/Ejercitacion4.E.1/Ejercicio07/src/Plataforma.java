import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Plataforma {
    private final Map<String, Set<Observador>> suscripciones = new ConcurrentHashMap<>();
    public void suscribir(String categoria, Observador usuario) {
        suscripciones.computeIfAbsent(categoria, k -> ConcurrentHashMap.newKeySet()).add(usuario);
    }
    public void cancelar(String categoria, Observador usuario) {
        Set<Observador> usuarios = suscripciones.get(categoria);
        if (usuarios != null) usuarios.remove(usuario);
    }
    public void publicar(Noticia publicacion) {
        Set<Observador> usuarios = suscripciones.get(publicacion.getClave());
        if (usuarios != null) for (Observador usuario : usuarios) usuario.recibir(publicacion);
    }
}
