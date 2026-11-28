import java.util.*;

public class Main {
    public static void main(String[] args) {
        Generador g=Generador.obtenerInstancia();
        for (int i=0;i<21;i++) g.emitir("Terminal " + (i%3+1));
        g.historial().forEach(System.out::println);
        System.out.println("Ultimo: " + g.ultimo());
    }
}
