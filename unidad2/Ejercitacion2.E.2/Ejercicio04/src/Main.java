import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Administrador a = Administrador.obtenerInstancia(), b = Administrador.obtenerInstancia();
        System.out.println("Primer prestamo: " + a.prestar("E1","Ana",LocalDate.now()));
        System.out.println("Prestamo duplicado: " + b.prestar("E1","Luis",LocalDate.now()));
        System.out.println("Activos de Ana: " + b.porSocio("Ana"));
        System.out.println("Devolucion: " + b.devolver("E1"));
        System.out.println("Devolucion inexistente: " + a.devolver("E1"));
        System.out.println("Nuevo prestamo: " + b.prestar("E1","Luis",LocalDate.now()));
    }
}
