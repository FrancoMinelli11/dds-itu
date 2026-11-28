import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Empleado {
    private final List<ObservadorAuditoria> observadores = new CopyOnWriteArrayList<>();
    private final String nombre;
    private String puesto;

    public Empleado(String nombre) { this.nombre = nombre; }

    public void suscribir(ObservadorAuditoria observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorAuditoria observador) {
        observadores.remove(observador);
    }

    public void modificarPuesto(String puesto) {
        if (puesto == null || puesto.isBlank()) throw new IllegalArgumentException("Puesto inválido");
        this.puesto = puesto;
        String mensaje = "Empleado " + nombre + ": nuevo puesto " + puesto;
        for (ObservadorAuditoria auditor : observadores) auditor.actualizar(mensaje);
    }

    public String getPuesto() {
        return puesto;
    }
}
