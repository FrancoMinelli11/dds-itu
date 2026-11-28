import java.util.HashMap;
import java.util.Map;

public class Selector {
    private final Map<String, CreadorEnemigo> creadores = new HashMap<>();
    public Selector() {
        creadores.put("soldado", new CreadorSoldado());
        creadores.put("drone", new CreadorDrone());
    }
    public Enemigo crear(String tipo) {
        CreadorEnemigo creador = creadores.get(tipo.toLowerCase());
        if (creador == null) throw new IllegalArgumentException("Tipo desconocido");
        return creador.crear();
    }
}
