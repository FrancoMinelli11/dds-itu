import java.time.Instant;

public final class RegistroAuditoria {
    private final Instant fecha;
    private final String cuenta;
    private final String nivel;
    private final String observador;
    private final String resultado;
    public RegistroAuditoria(String cuenta, String nivel, String observador, String resultado) {
        this.fecha = Instant.now();
        this.cuenta = cuenta;
        this.nivel = nivel;
        this.observador = observador;
        this.resultado = resultado;
    }
    public String toString() {
        return fecha + " | " + cuenta + " | " + nivel + " | " + observador + " | " + resultado;
    }
}
