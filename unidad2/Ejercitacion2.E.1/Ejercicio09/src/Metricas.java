import java.util.*;
import java.util.concurrent.atomic.LongAdder;

final class Metricas {
    private static final Metricas INSTANCIA = new Metricas();
    private final LongAdder operaciones = new LongAdder(), cantidad = new LongAdder(), latencia = new LongAdder();
    private Metricas() {
    }
    public static Metricas obtenerInstancia() {
        return INSTANCIA;
    }
    public void incrementar() {
        operaciones.increment();
    }
    public void registrarLatencia(long ms) {
        if (ms < 0) throw new IllegalArgumentException();
        cantidad.increment();
        latencia.add(ms);
    }
    public Map<String,Long> exportar() {
        return Map.of("operaciones",operaciones.sum(),"muestras",cantidad.sum(),"latencia_total_ms",latencia.sum());
    }
}
