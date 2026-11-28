import java.util.*;

final class Impresora {
    private static final Impresora INSTANCIA = new Impresora();
    private final Queue<Documento> cola = new ArrayDeque<>();
    private Impresora() {
    }
    public static Impresora obtenerInstancia() {
        return INSTANCIA;
    }
    public synchronized void encolar(Documento documento) {
        cola.add(Objects.requireNonNull(documento));
    }
    public synchronized void procesar() {
        while (!cola.isEmpty()) System.out.println("Impreso: " + cola.remove());
    }
}
