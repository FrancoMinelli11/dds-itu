# Ejercicio 2: Registro Centralizado de Actividades de la Biblioteca

## Objetivo
Utilizar Singleton para centralizar la incorporación y consulta de eventos provenientes de distintos módulos.

## Consigna
- Registrar actividades con fecha, hora, sector y descripción.
- Consultar el historial completo en el orden de incorporación.
- Filtrar las actividades por sector.
- Mostrar la cantidad total de eventos registrados.

### Restricciones técnicas
- Debe existir una única instancia del registro de actividades.
- Los tres sectores deben incorporar eventos al mismo registro.
- La colección interna debe ser privada y no debe poder modificarse directamente desde las consultas.
- No se permite resolver el ejercicio mediante una clase compuesta únicamente por métodos y atributos estáticos.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Actividad.java`: clase utilizada por el programa.
- `Registro.java`: clase utilizada por el programa.

## Código Main.java
```java
import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Registro.obtenerInstancia().registrar("Prestamos","Libro prestado");
        Registro.obtenerInstancia().registrar("Devoluciones","Libro devuelto");
        Registro.obtenerInstancia().registrar("Socios","Alta de socio");
        Registro r = Registro.obtenerInstancia();
        System.out.println("Historial:");
        r.historial().forEach(System.out::println);
        System.out.println("Prestamos: " + r.porSector("Prestamos"));
        System.out.println("Total: " + r.cantidad());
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio02__Main.png)

```text
Historial:
Actividad[fecha=2026-11-27T17:39:12.138730900, sector=Prestamos, descripcion=Libro prestado]
Actividad[fecha=2026-11-27T17:39:12.138730900, sector=Devoluciones, descripcion=Libro devuelto]
Actividad[fecha=2026-11-27T17:39:12.138730900, sector=Socios, descripcion=Alta de socio]
Prestamos: [Actividad[fecha=2026-11-27T17:39:12.138730900, sector=Prestamos, descripcion=Libro prestado]]
Total: 3
```

Las fechas y el orden de operaciones concurrentes pueden variar.
