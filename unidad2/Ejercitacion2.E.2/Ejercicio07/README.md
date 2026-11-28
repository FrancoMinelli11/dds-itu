# Ejercicio 7: Generador Central de Números de Atención

## Objetivo
Mantener un contador único mediante Singleton y compartirlo entre diferentes componentes.

## Consigna
- Generar números de atención consecutivos a partir de uno.
- Registrar desde qué terminal se solicitó cada número.
- Consultar el último número emitido sin incrementar el contador.
- Mostrar el historial de números entregados.

### Restricciones técnicas
- El contador debe pertenecer a una única instancia Singleton.
- Las terminales no deben poder modificar directamente el contador.
- Las tres terminales deben ejecutarse en el mismo proceso y solicitar números de forma secuencial.
- Se deben simular al menos veinte solicitudes alternadas sin generar números repetidos.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Numero.java`: clase utilizada por el programa.
- `Generador.java`: clase utilizada por el programa.

## Código Main.java
```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Generador g=Generador.obtenerInstancia();
        for (int i=0;i<21;i++) g.emitir("Terminal " + (i%3+1));
        g.historial().forEach(System.out::println);
        System.out.println("Ultimo: " + g.ultimo());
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio07__Main.png)

```text
Numero[valor=1, terminal=Terminal 1]
Numero[valor=2, terminal=Terminal 2]
Numero[valor=3, terminal=Terminal 3]
Numero[valor=4, terminal=Terminal 1]
Numero[valor=5, terminal=Terminal 2]
Numero[valor=6, terminal=Terminal 3]
Numero[valor=7, terminal=Terminal 1]
Numero[valor=8, terminal=Terminal 2]
Numero[valor=9, terminal=Terminal 3]
Numero[valor=10, terminal=Terminal 1]
Numero[valor=11, terminal=Terminal 2]
Numero[valor=12, terminal=Terminal 3]
Numero[valor=13, terminal=Terminal 1]
Numero[valor=14, terminal=Terminal 2]
Numero[valor=15, terminal=Terminal 3]
Numero[valor=16, terminal=Terminal 1]
Numero[valor=17, terminal=Terminal 2]
Numero[valor=18, terminal=Terminal 3]
Numero[valor=19, terminal=Terminal 1]
Numero[valor=20, terminal=Terminal 2]
Numero[valor=21, terminal=Terminal 3]
Ultimo: 21
```

Las fechas y el orden de operaciones concurrentes pueden variar.
