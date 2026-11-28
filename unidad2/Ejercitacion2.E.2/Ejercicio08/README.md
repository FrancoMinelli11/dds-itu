# Ejercicio 8: Registro Compartido de Movimientos de Insumos

## Objetivo
Centralizar información mediante Singleton y proteger la integridad de un registro compartido.

## Consigna
- Registrar movimientos con código de insumo, tipo de movimiento, cantidad, sector y fecha.
- Admitir movimientos de entrada y salida.
- Consultar el historial completo o filtrarlo por insumo y sector.
- Calcular el saldo de cada insumo a partir de sus movimientos.

### Restricciones técnicas
- Debe existir una única instancia del registro durante la ejecución.
- Los tres sectores deben utilizar el mismo objeto.
- Las cantidades deben ser positivas y las salidas no pueden superar el saldo disponible.
- Los movimientos registrados no deben poder editarse ni eliminarse desde el código cliente.
- El saldo inicial de cada insumo debe incorporarse mediante un movimiento de entrada.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Tipo.java`: clase utilizada por el programa.
- `Movimiento.java`: clase utilizada por el programa.
- `Registro.java`: clase utilizada por el programa.

## Código Main.java
```java
import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Registro r=Registro.obtenerInstancia();
        r.registrar("I1",Tipo.ENTRADA,50,"Deposito");
        r.registrar("I1",Tipo.SALIDA,10,"Consultorios");
        r.registrar("I1",Tipo.SALIDA,5,"Laboratorio");
        r.historial().forEach(System.out::println);
        System.out.println("Saldo: " + r.saldo("I1"));
        System.out.println("Laboratorio: " + r.filtrar("I1","Laboratorio"));
        try {
            r.registrar("I1",Tipo.SALIDA,100,"Laboratorio");
        } catch (IllegalArgumentException e) {
            System.out.println("Salida sin stock rechazada");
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio08__Main.png)

```text
Movimiento[codigo=I1, tipo=ENTRADA, cantidad=50, sector=Deposito, fecha=2026-11-27T17:39:19.367061700]
Movimiento[codigo=I1, tipo=SALIDA, cantidad=10, sector=Consultorios, fecha=2026-11-27T17:39:19.398314100]
Movimiento[codigo=I1, tipo=SALIDA, cantidad=5, sector=Laboratorio, fecha=2026-11-27T17:39:19.398314100]
Saldo: 35
Laboratorio: [Movimiento[codigo=I1, tipo=SALIDA, cantidad=5, sector=Laboratorio, fecha=2026-11-27T17:39:19.398314100]]
Salida sin stock rechazada
```

Las fechas y el orden de operaciones concurrentes pueden variar.
