import java.util.HashMap;
import java.util.Map;

public class Selector {
    private final Map<String, CreadorImportador> creadores = new HashMap<>();
    public Selector() {
        creadores.put("CSV", new CreadorCSV());
        creadores.put("XML", new CreadorXML());
        creadores.put("JSON", new CreadorJSON());
    }
    public CreadorImportador seleccionar(String tipo) {
        CreadorImportador creador = creadores.get(tipo);
        if (creador == null) throw new IllegalArgumentException("Formato desconocido");
        return creador;
    }
}
