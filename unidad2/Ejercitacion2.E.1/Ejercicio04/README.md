# Ejercicio 4: Servicio de Caché en Memoria

## Objetivo
Diseñar un Singleton funcional que gestione un estado interno dinámico accesible de forma transversal.

## Consigna
- Permitir almacenar, recuperar y eliminar elementos de la caché en memoria mediante claves únicas.
- Incluir un mecanismo interno de validación para verificar la existencia de claves y actualizar datos almacenados.

### Restricciones técnicas
- La estructura de datos interna que almacena la caché debe estar encapsulada dentro de la clase Singleton y protegida contra modificaciones externas no autorizadas.
- La implementación debe asegurar que la inicialización de la caché ocurra de forma diferida solo cuando se solicite por primera vez.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Cache.java`: clase utilizada por el programa.

## Código Main.java
```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Cache a = Cache.obtenerInstancia(), b = Cache.obtenerInstancia();
        a.guardar("u1","Ana");
        System.out.println("Usuario: " + b.obtener("u1"));
        b.actualizar("u1","Ana Perez");
        System.out.println("Actualizado: " + a.obtener("u1"));
        a.eliminar("u1");
        System.out.println("Existe: " + b.existe("u1"));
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio04__Main.png)

```text
Usuario: Ana
Actualizado: Ana Perez
Existe: false
```

Las fechas y el orden de operaciones concurrentes pueden variar.
