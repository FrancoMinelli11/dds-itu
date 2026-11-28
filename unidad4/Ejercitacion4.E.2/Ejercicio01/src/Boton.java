import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Boton {
    private final List<OyenteClic> observadores = new CopyOnWriteArrayList<>();
    private final String nombre;

    public Boton(String nombre) { this.nombre = nombre; }

    public void suscribir(OyenteClic observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(OyenteClic observador) {
        observadores.remove(observador);
    }

    public void hacerClic() {
        for (OyenteClic oyente : observadores) oyente.actualizar(nombre);
    }
}
