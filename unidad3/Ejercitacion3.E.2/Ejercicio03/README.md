# Ejercicio 3: Sistema de Alertas por Canal de Texto

## Objetivo
Utilizar el patrón Factory Method para estandarizar la creación de objetos que comparten un contrato común de comportamiento.

## Consigna
- Definir un contrato de alerta que reciba un mensaje de texto y ejecute su impresión o almacenamiento.
- Crear factorías concretas encargadas de producir alertadores por consola y por archivo de forma independiente.

### Restricciones técnicas
- Las clases consumidoras de las alertas deben interactuar exclusivamente con la interfaz abstracta del canal de salida.
- La creación de los objetos de alerta debe resolverse exclusivamente a través de los métodos de fábrica correspondientes.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Alerta.java`
- `AlertaConsola.java`
- `AlertaArchivo.java`
- `CreadorAlerta.java`
- `CreadorConsola.java`
- `CreadorArchivo.java`
- `Monitor.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        new Monitor(new CreadorConsola()).avisar("CPU elevada");
        new Monitor(new CreadorArchivo()).avisar("Memoria elevada");
        System.out.println("Alerta guardada en alertas.log");
    }
}
```

## Ejecutar en IntelliJ IDEA
Abrí esta carpeta como proyecto y ejecutá `Main`. Si abrís todo el repositorio, seleccioná el módulo de este ejercicio.

## Ejecutar en consola
Desde esta carpeta, con JDK 17:
```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Aclaración
La demostración agrega una línea al archivo alertas.log en el directorio de trabajo.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio03__Main.png)

```text
Consola: CPU elevada
Alerta guardada en alertas.log
```
