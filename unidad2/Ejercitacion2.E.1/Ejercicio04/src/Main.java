import java.util.*;

public class Main {
    public static void main(String[] args) {
        Cache a = Cache.obtenerInstancia(), b = Cache.obtenerInstancia();
        a.guardar("u1","Ana");
        System.out.println("Usuario: " + b.obtener("u1"));
        b.actualizar("u1","Ana Perez");
        System.out.println("Actualizado: " + a.obtener("u1"));
        a.eliminar("u1");
        System.out.println("Existe: " + b.existe("u1"));
    }
}
