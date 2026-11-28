# Ejercicio 1: Configuración Inicial de la Aplicación

## Objetivo
Comprender cómo restringir la instanciación de una clase a una única copia global accesible para toda la aplicación.

## Consigna
- Permitir cargar parámetros de configuración clave-valor una sola vez al arrancar el sistema.
- Proveer un mecanismo de consulta global para que cualquier parte de la aplicación pueda leer un parámetro a partir de su clave.

### Restricciones técnicas
- La clase debe poseer un constructor privado para impedir la creación de objetos mediante el operador de instanciación estándar.
- Debe incluir un método estático de acceso público que devuelva siempre la misma referencia única al objeto de configuración.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Configuracion.java`: clase utilizada por el programa.

## Código Main.java
```java
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Configuracion a = Configuracion.obtenerInstancia(), b = Configuracion.obtenerInstancia();
        System.out.println("Aplicacion: " + a.consultar("aplicacion"));
        System.out.println("Entorno: " + b.consultar("entorno"));
        System.out.println("Misma instancia: " + (a == b));
    }
}
```

## Ejecutar en IntelliJ IDEA
Abrí la carpeta de este ejercicio como proyecto y ejecutá `Main`. Para abrir toda la unidad, importá los archivos `.iml` de los ejercicios como módulos independientes.

## Ejecutar en consola
Desde la carpeta del ejercicio, con JDK 17:
```sh
javac -encoding UTF-8 -d out src/*.java
java -cp "out;src" Main
```

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio01__Main.png)


```text
Aplicacion: Sistema modular
Entorno: desarrollo
Misma instancia: true
```

Las fechas y el orden de operaciones concurrentes pueden variar.
