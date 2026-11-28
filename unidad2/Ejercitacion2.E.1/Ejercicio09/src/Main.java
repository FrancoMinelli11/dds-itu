import java.util.*;
import java.util.concurrent.atomic.LongAdder;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Metricas m = Metricas.obtenerInstancia();
        Thread a = new Thread(() -> {
            for (int i=0;i<1000;i++) {
                m.incrementar(); m.registrarLatencia(5);
            }
        } );
        Thread b = new Thread(() -> {
            for (int i=0;i<1000;i++) m.incrementar();
        } );
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("Resumen: " + m.exportar());
    }
}
