import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class BusEventos implements AutoCloseable {
    private final Map<String, List<ObservadorEvento>> suscriptores = new ConcurrentHashMap<>();
    private final ExecutorService ejecutor = Executors.newFixedThreadPool(4);

    public void suscribir(String tipo, ObservadorEvento observador) {
        suscriptores.computeIfAbsent(tipo, clave -> new CopyOnWriteArrayList<>()).add(observador);
    }

    public void desuscribir(String tipo, ObservadorEvento observador) {
        List<ObservadorEvento> lista = suscriptores.get(tipo);
        if (lista != null) lista.remove(observador);
    }

    public CompletableFuture<Void> publicar(Evento evento) {
        List<ObservadorEvento> lista = suscriptores.get(evento.getTipo());
        if (lista == null) return CompletableFuture.completedFuture(null);
        CompletableFuture<?>[] tareas = lista.stream().map(observador -> CompletableFuture.runAsync(() -> {
            try {
                observador.recibir(evento);
            } catch (Exception e) {
                System.out.println("Error en un observador: " + e.getMessage());
            }
        }, ejecutor)).toArray(CompletableFuture[]::new);
        return CompletableFuture.allOf(tareas);
    }

    public void close() {
        ejecutor.shutdown();
        try {
            if (!ejecutor.awaitTermination(10, TimeUnit.SECONDS)) ejecutor.shutdownNow();
        } catch (InterruptedException e) {
            ejecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
