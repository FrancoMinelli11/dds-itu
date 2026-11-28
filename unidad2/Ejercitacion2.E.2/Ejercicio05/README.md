# Ejercicio 5: Gestor Concurrente de Reservas de una Sala de Lectura

## Objetivo
Implementar un Singleton seguro ante concurrencia y proteger las operaciones sobre cupos compartidos.

## Consigna
- Administrar diez lugares para una misma franja horaria.
- Registrar reservas mediante un identificador de socio.
- Rechazar reservas duplicadas o solicitudes cuando no queden lugares.
- Cancelar reservas y recuperar el lugar correspondiente.
- Consultar las reservas activas y los lugares disponibles.

### Restricciones técnicas
- La creación de la instancia Singleton debe ser segura ante solicitudes concurrentes.
- La comprobación de disponibilidad y el registro de la reserva deben constituir una operación atómica.
- Se deben simular al menos treinta solicitudes concurrentes de socios diferentes.
- Las reservas activas nunca deben superar diez y la disponibilidad nunca debe ser negativa.
- Cancelar una reserva inexistente no debe aumentar los lugares disponibles.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Reservas.java`: clase utilizada por el programa.

## Código Main.java
```java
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio05__Main.png)

```text
Activas: 10, disponibles: 0
Duplicada aceptada: false
Cancelacion inexistente: false
Disponibles tras cancelar: 1
```

Las fechas y el orden de operaciones concurrentes pueden variar.
