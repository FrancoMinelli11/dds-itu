# Ejercicio 5: Automatización de Persianas según Sensor de Luz Solar

## Objetivo
Controlar la interacción segura en escenarios complejos de múltiples sujetos observables y dispositivos actuadores mediante una arquitectura desacoplada.

## Consigna
- Simular la variación de los niveles de luminosidad exterior reportados por el sensor fotoeléctrico.
- Activar de forma simultánea las respuestas mecánicas y eléctricas de los sistemas receptores vinculados al cambio lumínico.

### Restricciones técnicas
- La clase del sensor debe implementar el patrón Observer de manera que múltiples dispositivos actuadores puedan escuchar las variaciones de luz sin acoplamiento rígido.
- La adición de un nuevo dispositivo automatizado no debe requerir modificaciones en el código fuente del sensor.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorLuz.java`
- `SensorLuz.java`
- `Persianas.java`
- `Luces.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        SensorLuz sensor = new SensorLuz();
        sensor.suscribir(new Persianas());
        sensor.suscribir(new Luces());
        sensor.cambiarLuminosidad(85);
        sensor.cambiarLuminosidad(30);
    }
}
```

## Ejecutar en IntelliJ IDEA
Abrí esta carpeta como proyecto y ejecutá `Main`. Si abrís todo el repositorio, seleccioná el módulo correspondiente.

## Ejecutar en consola
Desde esta carpeta, con JDK 17:
```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Aclaración
La luminosidad y los dispositivos se simulan; el umbral de 70 es un ejemplo.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio05__Main.png)

```text
Persianas: cerrar
Luces: atenuar
Persianas: abrir
Luces: iluminación normal
```
