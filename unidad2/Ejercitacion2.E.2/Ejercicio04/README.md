# Ejercicio 4: Administrador Único de Préstamos

## Objetivo
Utilizar Singleton para mantener un estado compartido y aplicar reglas de negocio sobre un recurso identificado individualmente.

## Consigna
- Registrar préstamos indicando el identificador del ejemplar, el socio y la fecha.
- Impedir el préstamo de un ejemplar que ya se encuentre prestado.
- Registrar devoluciones para habilitar nuevamente el ejemplar.
- Consultar los préstamos activos de un socio.

### Restricciones técnicas
- Ambos mostradores deben utilizar la misma instancia del administrador.
- Cada ejemplar físico debe tener un identificador único, aunque pertenezca al mismo título.
- Las solicitudes se realizarán de forma secuencial dentro del mismo proceso.
- Una devolución de un ejemplar sin préstamo activo debe rechazarse sin modificar el estado.
- Se debe demostrar que un préstamo registrado desde un mostrador impide prestar el mismo ejemplar desde el otro.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Prestamo.java`: clase utilizada por el programa.
- `Administrador.java`: clase utilizada por el programa.

## Código Main.java
```java
import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Administrador a = Administrador.obtenerInstancia(), b = Administrador.obtenerInstancia();
        System.out.println("Primer prestamo: " + a.prestar("E1","Ana",LocalDate.now()));
        System.out.println("Prestamo duplicado: " + b.prestar("E1","Luis",LocalDate.now()));
        System.out.println("Activos de Ana: " + b.porSocio("Ana"));
        System.out.println("Devolucion: " + b.devolver("E1"));
        System.out.println("Devolucion inexistente: " + a.devolver("E1"));
        System.out.println("Nuevo prestamo: " + b.prestar("E1","Luis",LocalDate.now()));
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio04__Main.png)

```text
Primer prestamo: true
Prestamo duplicado: false
Activos de Ana: [Prestamo[ejemplar=E1, socio=Ana, fecha=2026-11-27]]
Devolucion: true
Devolucion inexistente: false
Nuevo prestamo: true
```

Las fechas y el orden de operaciones concurrentes pueden variar.
