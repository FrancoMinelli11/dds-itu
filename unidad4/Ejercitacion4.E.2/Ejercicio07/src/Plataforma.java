import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Plataforma {
    private final Map<String, Set<Observador>> suscripciones = new ConcurrentHashMap<>();
    public void suscribir(String canal, Observador usuario) {
        suscripciones.computeIfAbsent(canal, k -> ConcurrentHashMap.newKeySet()).add(usuario);
    }
    public void cancelar(String canal, Observador usuario) {
        Set<Observador> usuarios = suscripciones.get(canal);
        if (usuarios != null) usuarios.remove(usuario);
    }
    public void publicar(Video publicacion) {
        Set<Observador> usuarios = suscripciones.get(publicacion.getClave());
        if (usuarios != null) for (Observador usuario : usuarios) usuario.recibir(publicacion);
    }
}
