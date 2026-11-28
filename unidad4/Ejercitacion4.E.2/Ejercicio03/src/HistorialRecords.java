import java.util.ArrayList;
import java.util.List;

public class HistorialRecords implements ObservadorPuntaje {
    private final List<Integer> historial = new ArrayList<>();
    public void actualizar(int puntos) {
        historial.add(puntos);
        System.out.println("Récord registrado: " + puntos);
    }
    public List<Integer> getHistorial() { return List.copyOf(historial); }
}
