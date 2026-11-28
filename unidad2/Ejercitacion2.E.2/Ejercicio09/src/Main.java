import java.util.*;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Impresora p=Impresora.obtenerInstancia();
        ExecutorService hilos=Executors.newFixedThreadPool(10);
        for (int i=0;i<30;i++) {
            int id=i+1;
            hilos.submit(() -> Impresora.obtenerInstancia().encolar(new Documento(id,"Documento "+id,"Sector "+(id%3+1),2)));
        }
        hilos.shutdown();
        if (!hilos.awaitTermination(1,TimeUnit.MINUTES)) throw new IllegalStateException("Tiempo agotado");
        p.procesar();
        System.out.println("Total procesados: " + p.informe().size());
        System.out.println("Identificadores unicos: " + p.informe().stream().map(Documento::id).distinct().count());
    }
}
