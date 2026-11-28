import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Reproductor {
    private final List<ObservadorReproduccion> observadores = new CopyOnWriteArrayList<>();
    private String cancion = "Sin canción";
    private String estado = "detenido";

    public void suscribir(ObservadorReproduccion observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorReproduccion observador) {
        observadores.remove(observador);
    }

    public void cambiar(String cancion, String estado) {
        if (cancion == null || cancion.isBlank() || !("reproduciendo".equals(estado) || "pausado".equals(estado) || "detenido".equals(estado))) throw new IllegalArgumentException("Estado inválido");
        this.cancion = cancion;
        this.estado = estado;
        for (ObservadorReproduccion vista : observadores) vista.actualizar(this.cancion, this.estado);
    }
}
