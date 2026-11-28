import java.util.*;
import java.util.concurrent.*;

public class Documento {
    private final int id;
    private final String nombre;
    private final String sector;
    private final int paginas;

    public Documento(int id, String nombre, String sector, int paginas) {
        this.id = id;
        this.nombre = nombre;
        this.sector = sector;
        this.paginas = paginas;
    }

    public int id() {
        return id;
    }

    public String nombre() {
        return nombre;
    }

    public String sector() {
        return sector;
    }

    public int paginas() {
        return paginas;
    }

    @Override
    public String toString() {
        return "Documento[id=" + id + ", nombre=" + nombre + ", sector=" + sector + ", paginas=" + paginas + "]";
    }
}
