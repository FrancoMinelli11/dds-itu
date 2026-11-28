import java.time.LocalDate;
import java.util.*;

final class Administrador {
    private static final Administrador INSTANCIA = new Administrador();
    private final Map<String,Prestamo> activos = new HashMap<>();
    private Administrador() {
    }
    static Administrador obtenerInstancia() {
        return INSTANCIA;
    }
    boolean prestar(String ejemplar, String socio, LocalDate fecha) {
        return activos.putIfAbsent(ejemplar,new Prestamo(ejemplar,socio,fecha))==null;
    }
    boolean devolver(String ejemplar) {
        return activos.remove(ejemplar)!=null;
    }
    List<Prestamo> porSocio(String socio) {
        return activos.values().stream().filter(p -> p.socio().equals(socio)).toList();
    }
}
