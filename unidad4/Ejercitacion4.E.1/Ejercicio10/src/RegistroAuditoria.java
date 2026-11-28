import java.time.Instant;

public final class RegistroAuditoria {
    private final Instant fecha;
    private final String cliente;
    private final String nivel;
    private final String observador;
    private final String resultado;
    public RegistroAuditoria(String cliente, String nivel, String observador, String resultado) {
        this.fecha = Instant.now();
        this.cliente = cliente;
        this.nivel = nivel;
        this.observador = observador;
        this.resultado = resultado;
    }
    public String toString() {
        return fecha + " | " + cliente + " | " + nivel + " | " + observador + " | " + resultado;
    }
}
