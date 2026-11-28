import java.time.Instant;
import java.util.*;

public class Evento {
    private final long orden;
    private final Instant fecha;
    private final String sesion;
    private final String accion;

    public Evento(long orden, Instant fecha, String sesion, String accion) {
        this.orden = orden;
        this.fecha = fecha;
        this.sesion = sesion;
        this.accion = accion;
    }

    public long orden() {
        return orden;
    }

    public Instant fecha() {
        return fecha;
    }

    public String sesion() {
        return sesion;
    }

    public String accion() {
        return accion;
    }

    @Override
    public String toString() {
        return "Evento[orden=" + orden + ", fecha=" + fecha + ", sesion=" + sesion + ", accion=" + accion + "]";
    }
}
