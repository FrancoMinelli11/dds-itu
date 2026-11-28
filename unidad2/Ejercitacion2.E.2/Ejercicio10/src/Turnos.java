import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

final class Turnos {
    private static final Turnos INSTANCIA = new Turnos();
    private final Map<Horario,String> agenda = new LinkedHashMap<>();
    private Turnos() {
    }
    static Turnos obtenerInstancia() {
        return INSTANCIA;
    }
    synchronized void cargar(Horario h) {
        if (agenda.containsKey(h)) throw new IllegalArgumentException("Horario existente");
        agenda.put(h,null);
    }
    synchronized boolean reservar(Horario h, String paciente) {
        if (paciente==null || paciente.isBlank() || !agenda.containsKey(h) || agenda.get(h)!=null) return false;
        agenda.put(h,paciente);
        return true;
    }
    synchronized boolean cancelar(Horario h) {
        if (!agenda.containsKey(h) || agenda.get(h)==null) return false;
        agenda.put(h,null);
        return true;
    }
    synchronized Map<Horario,String> consultar() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(agenda));
    }
}
