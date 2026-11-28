# Ejercicio 10: Contenedor de Estado Global y Auditoría de Seguridad

## Objetivo
Diseñar un Singleton robusto de grado empresarial que combine seguridad contra alteraciones, consistencia de estado y trazabilidad estricta.

## Consigna
- Registrar eventos de auditoría asegurando que guarden un orden cronológico estricto e inalterable.
- Permitir la validación de la cantidad total de registros almacenados y la consulta de la traza completa de eventos.

### Restricciones técnicas
- La implementación del Singleton debe ser resistente a intentos de duplicación mediante mecanismos avanzados de protección de instancias.
- La gestión interna del estado de auditoría debe ser totalmente segura ante entornos de ejecución multihilo avanzados.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Evento.java`: clase utilizada por el programa.
- `Auditoria.java`: clase utilizada por el programa.

## Código Main.java
```java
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
```

## Ejecutar en IntelliJ IDEA
Abrí la carpeta de este ejercicio como proyecto y ejecutá `Main`. Para abrir toda la unidad, importá los archivos `.iml` de los ejercicios como módulos independientes.

La auditoría es una simulación en memoria: se pierde al finalizar el programa y no ofrece protección criptográfica ni almacenamiento permanente.

## Ejecutar en consola
Desde la carpeta del ejercicio, con JDK 17:
```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio10__Main.png)

```text
Cantidad: 2
Evento[orden=1, fecha=2026-11-27T20:39:09.980305Z, sesion=S1, accion=Transferencia]
Evento[orden=2, fecha=2026-11-27T20:39:09.982034500Z, sesion=S2, accion=Cambio de privilegios]
```

Las fechas y el orden de operaciones concurrentes pueden variar.
