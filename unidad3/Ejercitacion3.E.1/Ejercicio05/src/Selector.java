import java.util.HashMap;
import java.util.Map;

public class Selector {
    private final Map<String, CreadorPersonaje> creadores = new HashMap<>();
    public Selector() {
        creadores.put("guerrero", new CreadorGuerrero());
        creadores.put("mago", new CreadorMago());
        creadores.put("arquero", new CreadorArquero());
    }
    public Personaje crear(String tipo) {
        CreadorPersonaje creador = creadores.get(tipo.toLowerCase());
        if (creador == null) throw new IllegalArgumentException("Tipo desconocido");
        return creador.crear();
    }
}
