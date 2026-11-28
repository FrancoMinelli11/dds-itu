import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Registro.obtenerInstancia().registrar("Prestamos","Libro prestado");
        Registro.obtenerInstancia().registrar("Devoluciones","Libro devuelto");
        Registro.obtenerInstancia().registrar("Socios","Alta de socio");
        Registro r = Registro.obtenerInstancia();
        System.out.println("Historial:");
        r.historial().forEach(System.out::println);
        System.out.println("Prestamos: " + r.porSector("Prestamos"));
        System.out.println("Total: " + r.cantidad());
    }
}
