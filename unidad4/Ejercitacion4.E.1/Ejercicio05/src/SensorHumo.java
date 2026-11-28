import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SensorHumo {
    private final List<ObservadorHumo> observadores = new CopyOnWriteArrayList<>();
    private final String ubicacion;

    public SensorHumo(String ubicacion) { this.ubicacion = ubicacion; }

    public void suscribir(ObservadorHumo observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorHumo observador) {
        observadores.remove(observador);
    }

    public void detectarHumo() {
        for (ObservadorHumo receptor : observadores) receptor.actualizar(ubicacion);
    }
}
