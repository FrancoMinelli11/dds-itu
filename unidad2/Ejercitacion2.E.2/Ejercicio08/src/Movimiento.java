import java.time.LocalDateTime;
import java.util.*;

public class Movimiento {
    private final String codigo;
    private final Tipo tipo;
    private final int cantidad;
    private final String sector;
    private final LocalDateTime fecha;

    public Movimiento(String codigo, Tipo tipo, int cantidad, String sector, LocalDateTime fecha) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.sector = sector;
        this.fecha = fecha;
    }

    public String codigo() {
        return codigo;
    }

    public Tipo tipo() {
        return tipo;
    }

    public int cantidad() {
        return cantidad;
    }

    public String sector() {
        return sector;
    }

    public LocalDateTime fecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Movimiento[codigo=" + codigo + ", tipo=" + tipo + ", cantidad=" + cantidad + ", sector=" + sector + ", fecha=" + fecha + "]";
    }
}
