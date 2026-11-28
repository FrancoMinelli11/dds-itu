import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Producto {
    private final List<ObservadorStock> observadores = new CopyOnWriteArrayList<>();
    private final String nombre;
    private final int minimo;
    private int stock;

    public Producto(String nombre, int stock, int minimo) {
        if (nombre == null || nombre.isBlank() || stock < 0 || minimo < 0) throw new IllegalArgumentException("Producto inválido");
        this.nombre = nombre;
        this.stock = stock;
        this.minimo = minimo;
    }

    public void suscribir(ObservadorStock observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorStock observador) {
        observadores.remove(observador);
    }

    public void vender(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) throw new IllegalArgumentException("Venta inválida");
        stock -= cantidad;
        System.out.println("Stock actual: " + stock);
        if (stock < minimo) {
            for (ObservadorStock observador : observadores) observador.actualizar(nombre, stock);
        }
    }
}
