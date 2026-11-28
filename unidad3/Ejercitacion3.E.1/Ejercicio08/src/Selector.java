import java.util.HashMap;
import java.util.Map;

public class Selector {
    private final Map<String, CreadorCompresor> creadores = new HashMap<>();
    public Selector() {
        creadores.put("ZIP", new CreadorZIP());
        creadores.put("TAR", new CreadorTAR());
        creadores.put("GZ", new CreadorGZ());
    }
    public CreadorCompresor seleccionar(String tipo) {
        CreadorCompresor creador = creadores.get(tipo);
        if (creador == null) throw new IllegalArgumentException("Formato desconocido");
        return creador;
    }
}
