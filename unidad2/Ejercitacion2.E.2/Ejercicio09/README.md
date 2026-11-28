# Ejercicio 9: Cola Compartida de Impresión Administrativa

## Objetivo
Diferenciar la creación segura de un Singleton de la sincronización necesaria para operar sobre su estado.

## Consigna
- Encolar documentos con identificador único, nombre, sector y cantidad de páginas.
- Recibir solicitudes desde varios hilos.
- Procesar los documentos en el orden en que fueron incorporados a la cola.
- Emitir un informe de los trabajos procesados.

### Restricciones técnicas
- Todos los hilos deben obtener la misma instancia del gestor de impresión.
- Tanto la creación de la instancia como las operaciones sobre la cola deben ser seguras ante concurrencia.
- Se deben enviar al menos treinta documentos desde diez hilos.
- Cada documento debe procesarse exactamente una vez.
- La impresión debe simularse mediante mensajes, sin requerir una impresora real.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Documento.java`: clase utilizada por el programa.
- `Impresora.java`: clase utilizada por el programa.

## Código Main.java
```java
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio09__Main.png)

```text
Impreso: Documento[id=6, nombre=Documento 6, sector=Sector 1, paginas=2]
Impreso: Documento[id=4, nombre=Documento 4, sector=Sector 2, paginas=2]
Impreso: Documento[id=5, nombre=Documento 5, sector=Sector 3, paginas=2]
Impreso: Documento[id=3, nombre=Documento 3, sector=Sector 1, paginas=2]
Impreso: Documento[id=10, nombre=Documento 10, sector=Sector 2, paginas=2]
Impreso: Documento[id=1, nombre=Documento 1, sector=Sector 2, paginas=2]
Impreso: Documento[id=7, nombre=Documento 7, sector=Sector 2, paginas=2]
Impreso: Documento[id=9, nombre=Documento 9, sector=Sector 1, paginas=2]
Impreso: Documento[id=8, nombre=Documento 8, sector=Sector 3, paginas=2]
Impreso: Documento[id=2, nombre=Documento 2, sector=Sector 3, paginas=2]
Impreso: Documento[id=11, nombre=Documento 11, sector=Sector 3, paginas=2]
Impreso: Documento[id=12, nombre=Documento 12, sector=Sector 1, paginas=2]
Impreso: Documento[id=15, nombre=Documento 15, sector=Sector 1, paginas=2]
Impreso: Documento[id=14, nombre=Documento 14, sector=Sector 3, paginas=2]
Impreso: Documento[id=16, nombre=Documento 16, sector=Sector 2, paginas=2]
Impreso: Documento[id=17, nombre=Documento 17, sector=Sector 3, paginas=2]
Impreso: Documento[id=13, nombre=Documento 13, sector=Sector 2, paginas=2]
Impreso: Documento[id=19, nombre=Documento 19, sector=Sector 2, paginas=2]
Impreso: Documento[id=20, nombre=Documento 20, sector=Sector 3, paginas=2]
Impreso: Documento[id=21, nombre=Documento 21, sector=Sector 1, paginas=2]
Impreso: Documento[id=22, nombre=Documento 22, sector=Sector 2, paginas=2]
Impreso: Documento[id=23, nombre=Documento 23, sector=Sector 3, paginas=2]
Impreso: Documento[id=25, nombre=Documento 25, sector=Sector 2, paginas=2]
Impreso: Documento[id=24, nombre=Documento 24, sector=Sector 1, paginas=2]
Impreso: Documento[id=26, nombre=Documento 26, sector=Sector 3, paginas=2]
Impreso: Documento[id=27, nombre=Documento 27, sector=Sector 1, paginas=2]
Impreso: Documento[id=28, nombre=Documento 28, sector=Sector 2, paginas=2]
Impreso: Documento[id=18, nombre=Documento 18, sector=Sector 1, paginas=2]
Impreso: Documento[id=29, nombre=Documento 29, sector=Sector 3, paginas=2]
Impreso: Documento[id=30, nombre=Documento 30, sector=Sector 1, paginas=2]
Total procesados: 30
Identificadores unicos: 30
```

Las fechas y el orden de operaciones concurrentes pueden variar.
