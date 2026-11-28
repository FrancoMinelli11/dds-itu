import java.util.*;
import java.util.concurrent.*;

final class Reservas {
    private static final Reservas INSTANCIA = new Reservas();
    private final Set<String> socios = new LinkedHashSet<>();
    private Reservas() {
    }
    static Reservas obtenerInstancia() {
        return INSTANCIA;
    }
    synchronized boolean reservar(String socio) {
        if (socios.size()>=10 || socios.contains(socio)) return false;
        return socios.add(socio);
    }
    synchronized boolean cancelar(String socio) {
        return socios.remove(socio);
    }
    synchronized int disponibles() {
        return 10-socios.size();
    }
    synchronized Set<String> activas() {
        return Set.copyOf(socios);
    }
}
