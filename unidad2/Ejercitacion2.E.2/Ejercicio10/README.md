# Ejercicio 10: Administrador Concurrente de Turnos de Consultorio

## Objetivo
Integrar Singleton, estado compartido y operaciones atómicas para evitar asignaciones duplicadas.

## Consigna
- Cargar una agenda de horarios disponibles por profesional y fecha.
- Reservar un turno indicando paciente, profesional, fecha y horario.
- Rechazar solicitudes para horarios ya ocupados.
- Cancelar turnos y liberar el horario correspondiente.
- Consultar la agenda actualizada desde ambos componentes.

### Restricciones técnicas
- Debe existir una única instancia del administrador de turnos, creada de forma segura ante concurrencia.
- La verificación de disponibilidad y la asignación deben ejecutarse como una operación atómica.
- Se debe simular que al menos veinte hilos intentan reservar el mismo turno.
- Solo una de esas solicitudes debe resultar exitosa.
- Cancelar un turno inexistente no debe modificar la agenda.
- Se deben utilizar datos ficticios de pacientes y mantener toda la simulación dentro de un único proceso.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Horario.java`: clase utilizada por el programa.
- `Turnos.java`: clase utilizada por el programa.

## Código Main.java
```java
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
```

## Ejecutar en IntelliJ IDEA
Abrí la carpeta de este ejercicio como proyecto y ejecutá `Main`. Para abrir toda la unidad, importá los archivos `.iml` de los ejercicios como módulos independientes.

## Ejecutar en consola
Desde la carpeta del ejercicio, con JDK 17:
```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio10__Main.png)

```text
Reservas exitosas: 1
Agenda de recepcion: {Horario[profesional=Dra. Ejemplo, fecha=2027-01-10, hora=10:00]=Paciente ficticio 9}
Cancelado: true
Cancelacion inexistente: false
Agenda de autoservicio: {Horario[profesional=Dra. Ejemplo, fecha=2027-01-10, hora=10:00]=null}
```

Las fechas y el orden de operaciones concurrentes pueden variar.
