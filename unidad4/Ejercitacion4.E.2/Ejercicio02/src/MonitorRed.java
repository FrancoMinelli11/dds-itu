import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MonitorRed {
    private final List<ObservadorRed> observadores = new CopyOnWriteArrayList<>();
    private String estado = "Desconectado";

    public void suscribir(ObservadorRed observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    public void desuscribir(ObservadorRed observador) {
        observadores.remove(observador);
    }

    public void cambiarEstado(String nuevo) {
        if (!"Conectado".equals(nuevo) && !"Desconectado".equals(nuevo) && !"Intermitente".equals(nuevo)) throw new IllegalArgumentException("Estado inválido");
        if (!estado.equals(nuevo)) {
            estado = nuevo;
            for (ObservadorRed vista : observadores) vista.actualizar(estado);
        }
    }
}
