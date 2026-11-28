import java.time.LocalDateTime;
import java.util.*;

public class Actividad {
    private final LocalDateTime fecha;
    private final String sector;
    private final String descripcion;

    public Actividad(LocalDateTime fecha, String sector, String descripcion) {
        this.fecha = fecha;
        this.sector = sector;
        this.descripcion = descripcion;
    }

    public LocalDateTime fecha() {
        return fecha;
    }

    public String sector() {
        return sector;
    }

    public String descripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return "Actividad[fecha=" + fecha + ", sector=" + sector + ", descripcion=" + descripcion + "]";
    }
}
