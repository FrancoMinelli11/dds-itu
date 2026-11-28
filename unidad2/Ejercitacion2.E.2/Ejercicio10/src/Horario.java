import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Horario {
    private final String profesional;
    private final LocalDate fecha;
    private final LocalTime hora;

    public Horario(String profesional, LocalDate fecha, LocalTime hora) {
        this.profesional = profesional;
        this.fecha = fecha;
        this.hora = hora;
    }

    public String profesional() {
        return profesional;
    }

    public LocalDate fecha() {
        return fecha;
    }

    public LocalTime hora() {
        return hora;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (!(objeto instanceof Horario)) return false;
        Horario otro = (Horario) objeto;
        return java.util.Objects.equals(profesional, otro.profesional)
                && java.util.Objects.equals(fecha, otro.fecha)
                && java.util.Objects.equals(hora, otro.hora);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(profesional, fecha, hora);
    }

    @Override
    public String toString() {
        return "Horario[profesional=" + profesional + ", fecha=" + fecha + ", hora=" + hora + "]";
    }
}
