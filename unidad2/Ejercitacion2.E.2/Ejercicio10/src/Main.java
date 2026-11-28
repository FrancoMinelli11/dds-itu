import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Turnos t=Turnos.obtenerInstancia();
        Horario h=new Horario("Dra. Ejemplo",LocalDate.of(2027,1,10),LocalTime.of(10,0));
        t.cargar(h);
        ExecutorService hilos=Executors.newFixedThreadPool(20);
        CountDownLatch inicio=new CountDownLatch(1);
        AtomicInteger exitos=new AtomicInteger();
        for (int i=0;i<20;i++) {
            String paciente="Paciente ficticio "+i;
            hilos.submit(() -> {
                try {
                    inicio.await(); if (Turnos.obtenerInstancia().reservar(h,paciente)) exitos.incrementAndGet();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } );
        }
        inicio.countDown();
        hilos.shutdown();
        if (!hilos.awaitTermination(1,TimeUnit.MINUTES)) throw new IllegalStateException("Tiempo agotado");
        System.out.println("Reservas exitosas: " + exitos.get());
        System.out.println("Agenda de recepcion: " + t.consultar());
        System.out.println("Cancelado: " + t.cancelar(h));
        System.out.println("Cancelacion inexistente: " + t.cancelar(h));
        System.out.println("Agenda de autoservicio: " + Turnos.obtenerInstancia().consultar());
    }
}
