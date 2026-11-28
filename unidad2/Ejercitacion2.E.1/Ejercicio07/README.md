# Ejercicio 7: Cola de Impresión Centralizada

## Objetivo
Implementar un Singleton que coordine una estructura de datos tipo cola bajo un entorno de múltiples peticiones concurrentes.

## Consigna
- Permitir encolar nuevos documentos con metadatos asociados (nombre del archivo y autor).
- Procesar secuencialmente los documentos de la cola simulando la impresión física y eliminándolos conforme se completan.

### Restricciones técnicas
- La estructura de la cola y los métodos de encolado y desencolado deben residir exclusivamente dentro de la instancia Singleton.
- La implementación debe contemplar mecanismos de seguridad ante concurrencia para evitar condiciones de carrera al manipular la estructura de datos.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Documento.java`: clase utilizada por el programa.
- `Impresora.java`: clase utilizada por el programa.

## Código Main.java
```java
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio07__Main.png)

```text
Impreso: Documento[nombre=informe.pdf, autor=Ana]
Impreso: Documento[nombre=factura.pdf, autor=Luis]
```

Las fechas y el orden de operaciones concurrentes pueden variar.
