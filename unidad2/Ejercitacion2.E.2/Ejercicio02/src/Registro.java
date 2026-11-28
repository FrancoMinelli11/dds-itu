import java.time.LocalDateTime;
import java.util.*;

final class Registro {
    private static final Registro INSTANCIA = new Registro();
    private final List<Actividad> actividades = new ArrayList<>();
    private Registro() {
    }
    static Registro obtenerInstancia() {
        return INSTANCIA;
    }
    void registrar(String sector, String descripcion) {
        actividades.add(new Actividad(LocalDateTime.now(),sector,descripcion));
    }
    List<Actividad> historial() {
        return List.copyOf(actividades);
    }
    List<Actividad> porSector(String sector) {
        return actividades.stream().filter(a -> a.sector().equalsIgnoreCase(sector)).toList();
    }
    int cantidad() {
        return actividades.size();
    }
}
