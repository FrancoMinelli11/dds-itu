import java.util.*;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Reservas r = Reservas.obtenerInstancia();
        ExecutorService hilos = Executors.newFixedThreadPool(30);
        CountDownLatch inicio = new CountDownLatch(1);
        for (int i=1;i<=30;i++) {
            String socio="Socio"+i;
            hilos.submit(() -> {
                try {
                    inicio.await(); r.reservar(socio);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } );
        }
        inicio.countDown();
        hilos.shutdown();
        if (!hilos.awaitTermination(1,TimeUnit.MINUTES)) throw new IllegalStateException("Tiempo agotado");
        System.out.println("Activas: " + r.activas().size() + ", disponibles: " + r.disponibles());
        String socio = r.activas().iterator().next();
        System.out.println("Duplicada aceptada: " + r.reservar(socio));
        System.out.println("Cancelacion inexistente: " + r.cancelar("ausente"));
        r.cancelar(socio);
        System.out.println("Disponibles tras cancelar: " + r.disponibles());
    }
}
