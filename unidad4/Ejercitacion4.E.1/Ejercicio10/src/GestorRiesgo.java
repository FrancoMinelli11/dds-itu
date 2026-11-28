import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class GestorRiesgo {
    private final List<ObservadorRiesgo> observadores = new CopyOnWriteArrayList<>();
    private final List<RegistroAuditoria> auditoria = new ArrayList<>();
    private final Map<String, String> riesgos = new HashMap<>();

    public void suscribir(ObservadorRiesgo observador) {
        if (observador == null) throw new IllegalArgumentException("Observador inválido");
        observadores.add(observador);
    }
    public void desuscribir(ObservadorRiesgo observador) { observadores.remove(observador); }

    public synchronized void cambiarRiesgo(String cliente, String nivel) {
        if (cliente == null || cliente.isBlank() || nivel == null || nivel.isBlank()) throw new IllegalArgumentException("Datos inválidos");
        riesgos.put(cliente, nivel);
        for (ObservadorRiesgo observador : observadores) {
            String resultado;
            String nombre = "Observador desconocido";
            try {
                nombre = observador.getNombre();
                observador.procesar(cliente, nivel);
                resultado = "OK";
            } catch (Exception e) {
                resultado = "ERROR: " + e.getMessage();
            }
            auditoria.add(new RegistroAuditoria(cliente, nivel, nombre, resultado));
        }
    }
    public synchronized String consultarRiesgo(String cliente) { return riesgos.get(cliente); }
    public synchronized List<RegistroAuditoria> getAuditoria() { return List.copyOf(auditoria); }
}
