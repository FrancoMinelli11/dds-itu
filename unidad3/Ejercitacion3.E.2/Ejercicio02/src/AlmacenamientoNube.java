import java.util.HashMap;
import java.util.Map;

public class AlmacenamientoNube implements Almacenamiento {
    private final Map<String, String> archivos = new HashMap<>();
    public void guardar(String nombre, String contenido) { archivos.put(nombre, contenido); }
    public String recuperar(String nombre) { return archivos.get(nombre); }
}
