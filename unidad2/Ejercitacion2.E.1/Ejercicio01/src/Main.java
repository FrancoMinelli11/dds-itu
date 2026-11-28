import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Configuracion a = Configuracion.obtenerInstancia(), b = Configuracion.obtenerInstancia();
        System.out.println("Aplicacion: " + a.consultar("aplicacion"));
        System.out.println("Entorno: " + b.consultar("entorno"));
        System.out.println("Misma instancia: " + (a == b));
    }
}
