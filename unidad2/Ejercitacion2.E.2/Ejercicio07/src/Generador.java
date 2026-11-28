import java.util.*;

final class Generador {
    private static final Generador INSTANCIA = new Generador();
    private int ultimo;
    private final List<Numero> historial = new ArrayList<>();
    private Generador() {
    }
    static Generador obtenerInstancia() {
        return INSTANCIA;
    }
    int emitir(String terminal) {
        int valor=++ultimo;
        historial.add(new Numero(valor,terminal));
        return valor;
    }
    int ultimo() {
        return ultimo;
    }
    List<Numero> historial() {
        return List.copyOf(historial);
    }
}
