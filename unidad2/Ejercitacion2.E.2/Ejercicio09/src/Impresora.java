import java.util.*;
import java.util.concurrent.*;

final class Impresora {
    private static final Impresora INSTANCIA = new Impresora();
    private final Queue<Documento> cola = new ArrayDeque<>();
    private final Set<Integer> ids = new HashSet<>();
    private final List<Documento> procesados = new ArrayList<>();
    private Impresora() {
    }
    static Impresora obtenerInstancia() {
        return INSTANCIA;
    }
    synchronized void encolar(Documento d) {
        if (d.paginas()<=0 || !ids.add(d.id())) throw new IllegalArgumentException("Documento invalido o duplicado");
        cola.add(d);
    }
    synchronized void procesar() {
        while (!cola.isEmpty()) {
            Documento d=cola.remove();
            procesados.add(d);
            System.out.println("Impreso: " + d);
        }
    }
    synchronized List<Documento> informe() {
        return List.copyOf(procesados);
    }
}
