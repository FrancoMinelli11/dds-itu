import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SensorTemperatura {
    private final List<ObservadorTemperatura> observadores = new CopyOnWriteArrayList<>();
    private double temperatura;

    public void suscribir(ObservadorTemperatura observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorTemperatura observador) {
        observadores.remove(observador);
    }

    public void cambiarTemperatura(double temperatura) {
        if (!Double.isFinite(temperatura)) throw new IllegalArgumentException("Temperatura inválida");
        this.temperatura = temperatura;
        for (ObservadorTemperatura observador : observadores) observador.actualizar(this.temperatura);
    }
}
