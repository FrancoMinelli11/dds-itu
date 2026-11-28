# Ejercicio 3: Catálogo Compartido de Libros

## Objetivo
Administrar una colección compartida mediante una instancia Singleton con operaciones controladas.

## Consigna
- Incorporar libros con código único, título, autor y cantidad de ejemplares.
- Buscar libros por título o autor.
- Actualizar la cantidad de ejemplares de un libro.
- Consultar desde ambas pantallas el mismo catálogo actualizado.

### Restricciones técnicas
- El catálogo debe administrarse mediante una única instancia Singleton.
- No se deben aceptar códigos duplicados, títulos vacíos ni cantidades negativas.
- La colección de libros debe permanecer encapsulada.
- Se debe demostrar que un libro agregado desde la pantalla del personal aparece en la pantalla de consulta sin volver a cargar los datos.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Libro.java`: clase utilizada por el programa.
- `Catalogo.java`: clase utilizada por el programa.

## Código Main.java
```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Catalogo personal = Catalogo.obtenerInstancia(), consulta = Catalogo.obtenerInstancia();
        personal.agregar(new Libro("L1","El Aleph","Borges",2));
        System.out.println("Consulta: " + consulta.buscar("Borges"));
        personal.actualizar("L1",3);
        System.out.println("Actualizado: " + consulta.todos());
        try {
            personal.agregar(new Libro("L1","Otro","Autor",1));
        } catch (IllegalArgumentException e) {
            System.out.println("Codigo duplicado rechazado");
        }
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio03__Main.png)

```text
Consulta: [Libro[codigo=L1, titulo=El Aleph, autor=Borges, ejemplares=2]]
Actualizado: [Libro[codigo=L1, titulo=El Aleph, autor=Borges, ejemplares=3]]
Codigo duplicado rechazado
```

Las fechas y el orden de operaciones concurrentes pueden variar.
