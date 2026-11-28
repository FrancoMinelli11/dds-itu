import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Juego {
    private final List<ObservadorPuntaje> observadores = new CopyOnWriteArrayList<>();
    private int puntos;

    public void suscribir(ObservadorPuntaje observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorPuntaje observador) {
        observadores.remove(observador);
    }

    public void sumarPuntos(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Los puntos deben ser positivos");
        puntos += cantidad;
        for (ObservadorPuntaje observador : observadores) observador.actualizar(puntos);
    }
}
