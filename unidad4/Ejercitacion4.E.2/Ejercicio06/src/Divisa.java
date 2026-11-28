import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Divisa {
    private final List<ObservadorCotizacion> observadores = new CopyOnWriteArrayList<>();
    private final String nombre;
    private double precio;

    public Divisa(String nombre, double precio) {
        if (nombre == null || nombre.isBlank() || !Double.isFinite(precio) || precio <= 0) throw new IllegalArgumentException("Cotización inválida");
        this.nombre = nombre;
        this.precio = precio;
    }

    public void suscribir(ObservadorCotizacion observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorCotizacion observador) {
        observadores.remove(observador);
    }

    public synchronized void actualizarPrecio(double nuevo) {
        if (!Double.isFinite(nuevo) || nuevo <= 0) throw new IllegalArgumentException("Precio inválido");
        double variacion = (nuevo - precio) * 100 / precio;
        precio = nuevo;
        for (ObservadorCotizacion panel : observadores) panel.actualizar(nombre, precio, variacion);
    }
}
