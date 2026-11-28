import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Inventario {
    private final List<ObservadorInventario> observadores = new CopyOnWriteArrayList<>();
    private final String producto;
    private int stock;

    public Inventario(String producto, int stock) {
        if (stock < 0) throw new IllegalArgumentException("Stock inválido");
        this.producto = producto;
        this.stock = stock;
    }

    public void suscribir(ObservadorInventario observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorInventario observador) {
        observadores.remove(observador);
    }

    public void vender(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) throw new IllegalArgumentException("Venta inválida");
        stock -= cantidad;
        for (ObservadorInventario oyente : observadores) oyente.actualizar(producto, stock);
    }
}
