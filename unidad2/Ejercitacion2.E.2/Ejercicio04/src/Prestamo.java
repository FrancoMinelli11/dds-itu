import java.time.LocalDate;
import java.util.*;

public class Prestamo {
    private final String ejemplar;
    private final String socio;
    private final LocalDate fecha;

    public Prestamo(String ejemplar, String socio, LocalDate fecha) {
        this.ejemplar = ejemplar;
        this.socio = socio;
        this.fecha = fecha;
    }

    public String ejemplar() {
        return ejemplar;
    }

    public String socio() {
        return socio;
    }

    public LocalDate fecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Prestamo[ejemplar=" + ejemplar + ", socio=" + socio + ", fecha=" + fecha + "]";
    }
}
