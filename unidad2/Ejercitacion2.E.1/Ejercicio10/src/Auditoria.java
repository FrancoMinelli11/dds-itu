import java.time.Instant;
import java.util.*;

enum Auditoria {
    INSTANCIA;
    private final List<Evento> eventos = new ArrayList<>();
    public synchronized void registrar(String sesion, String accion) {
        Instant ahora = Instant.now();
        if (!eventos.isEmpty() && !ahora.isAfter(eventos.get(eventos.size()-1).fecha())) ahora = eventos.get(eventos.size()-1).fecha().plusNanos(1);
        eventos.add(new Evento(eventos.size()+1L, ahora, Objects.requireNonNull(sesion), Objects.requireNonNull(accion)));
    }
    public synchronized int cantidad() {
        return eventos.size();
    }
    public synchronized List<Evento> consultar() {
        return List.copyOf(eventos);
    }
}
