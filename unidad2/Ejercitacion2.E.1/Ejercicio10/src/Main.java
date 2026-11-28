import java.time.Instant;
import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Auditoria a = Auditoria.INSTANCIA;
        Thread t1 = new Thread(() -> a.registrar("S1","Transferencia"));
        Thread t2 = new Thread(() -> a.registrar("S2","Cambio de privilegios"));
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Cantidad: " + a.cantidad());
        a.consultar().forEach(System.out::println);
    }
}
