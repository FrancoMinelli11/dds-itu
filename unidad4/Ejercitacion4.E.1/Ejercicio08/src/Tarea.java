import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Tarea {
    private final List<ObservadorTarea> observadores = new CopyOnWriteArrayList<>();
    private final String nombre;
    private String estado = "pendiente";

    public Tarea(String nombre) { this.nombre = nombre; }

    public void suscribir(ObservadorTarea observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorTarea observador) {
        observadores.remove(observador);
    }

    public void cambiarEstado(String nuevo) {
        if (nuevo == null || nuevo.isBlank()) throw new IllegalArgumentException("Estado inválido");
        estado = nuevo;
        for (ObservadorTarea oyente : observadores) oyente.actualizar(nombre, estado);
    }
}
