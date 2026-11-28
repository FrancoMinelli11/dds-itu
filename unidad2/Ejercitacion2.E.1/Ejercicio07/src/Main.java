import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Impresora i = Impresora.obtenerInstancia();
        Thread a = new Thread(() -> i.encolar(new Documento("informe.pdf","Ana")));
        Thread b = new Thread(() -> i.encolar(new Documento("factura.pdf","Luis")));
        a.start();
        b.start();
        a.join();
        b.join();
        i.procesar();
    }
}
