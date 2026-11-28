# Ejercicio 9: Sistema de Monitoreo de Métricas de Rendimiento

## Objetivo
Combinar el patrón Singleton con estructuras de agregación de datos y manejo eficiente de memoria bajo alta carga operativa.

## Consigna
- Registrar incrementos de contadores de rendimiento y tiempos de latencia desde cualquier punto de la aplicación.
- Proveer un método de exportación que devuelva un resumen consolidado de todas las métricas acumuladas hasta el momento.

### Restricciones técnicas
- El Singleton debe gestionar la sincronización de hilos de forma optimizada, evitando bloqueos excesivos globales.
- La clase debe prevenir la pérdida de datos o desbordamiento de memoria mediante una estrategia interna de control de capacidad o limpieza de métricas cuando alcancen un umbral determinado.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Metricas.java`: clase utilizada por el programa.

## Código Main.java
```java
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
```

## Ejecutar en IntelliJ IDEA
Abrí la carpeta de este ejercicio como proyecto y ejecutá `Main`. Para abrir toda la unidad, importá los archivos `.iml` de los ejercicios como módulos independientes.

Las métricas se acumulan sin guardar cada muestra. Si se consulta mientras hay operaciones en curso, el resumen es aproximado.

## Ejecutar en consola
Desde la carpeta del ejercicio, con JDK 17:
```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio09__Main.png)

```text
Resumen: {operaciones=2000, muestras=1000, latencia_total_ms=5000}
```

Las fechas y el orden de operaciones concurrentes pueden variar.
