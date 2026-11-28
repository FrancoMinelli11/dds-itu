import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SensorLuz {
    private final List<ObservadorLuz> observadores = new CopyOnWriteArrayList<>();
    private int luminosidad;

    public void suscribir(ObservadorLuz observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorLuz observador) {
        observadores.remove(observador);
    }

    public void cambiarLuminosidad(int valor) {
        if (valor < 0 || valor > 100) throw new IllegalArgumentException("La luminosidad debe estar entre 0 y 100");
        luminosidad = valor;
        for (ObservadorLuz dispositivo : observadores) dispositivo.actualizar(luminosidad);
    }
}
