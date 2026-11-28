import java.util.*;

public class Main {
    public static void main(String[] args) {
        Catalogo personal = Catalogo.obtenerInstancia(), consulta = Catalogo.obtenerInstancia();
        personal.agregar(new Libro("L1","El Aleph","Borges",2));
        System.out.println("Consulta: " + consulta.buscar("Borges"));
        personal.actualizar("L1",3);
        System.out.println("Actualizado: " + consulta.todos());
        try {
            personal.agregar(new Libro("L1","Otro","Autor",1));
        } catch (IllegalArgumentException e) {
            System.out.println("Codigo duplicado rechazado");
        }
    }
}
