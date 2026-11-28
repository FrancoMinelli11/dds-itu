import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Producto {
    private final List<ObservadorPrecio> observadores = new CopyOnWriteArrayList<>();
    private final String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        if (nombre == null || nombre.isBlank() || !Double.isFinite(precio) || precio <= 0) throw new IllegalArgumentException("Producto inválido");
        this.nombre = nombre;
        this.precio = precio;
    }

    public void suscribir(ObservadorPrecio observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorPrecio observador) {
        observadores.remove(observador);
    }

    public void cambiarPrecio(double nuevo) {
        if (!Double.isFinite(nuevo) || nuevo <= 0) throw new IllegalArgumentException("Precio inválido");
        double anterior = precio;
        precio = nuevo;
        if (nuevo < anterior) {
            double descuento = (anterior - nuevo) * 100 / anterior;
            for (ObservadorPrecio observador : observadores) observador.actualizar(nombre, nuevo, descuento);
        }
    }
}
