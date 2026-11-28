import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Registro {
    private final Map<String, CreadorConector> creadores = new ConcurrentHashMap<>();
    private final Map<String, AtomicInteger> iniciados = new ConcurrentHashMap<>();
    public void registrar(String protocolo, CreadorConector creador) {
        if (protocolo == null || protocolo.isBlank() || creador == null) throw new IllegalArgumentException("Registro inválido");
        creadores.put(protocolo, creador);
    }
    public Conector crear(String protocolo, String direccion, String clave) {
        CreadorConector creador = creadores.get(protocolo);
        if (creador == null) throw new IllegalArgumentException("Protocolo desconocido");
        Conector conector = creador.crear(direccion, clave);
        try {
            conector.iniciar();
            iniciados.computeIfAbsent(protocolo, k -> new AtomicInteger()).incrementAndGet();
            return conector;
        } catch (RuntimeException e) {
            conector.close();
            throw new IllegalStateException("Falló la inicialización de " + protocolo, e);
        }
    }
    public int cantidad(String protocolo) {
        AtomicInteger cantidad = iniciados.get(protocolo);
        return cantidad == null ? 0 : cantidad.get();
    }
}
