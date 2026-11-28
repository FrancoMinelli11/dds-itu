# Ejercicio 5: Monitor de Sensores de Humos en Edificio Inteligente

## Objetivo
Controlar la interacción segura en escenarios complejos de múltiples sujetos observables y observadores mediante una arquitectura desacoplada.

## Consigna
- Simular la detección de humo en un sensor específico, enviando una señal de emergencia con la ubicación exacta.
- Activar de forma coordinada las respuestas físicas de los sistemas receptores vinculados a dicha zona.

### Restricciones técnicas
- La clase del sensor debe implementar el patrón Observer de manera que múltiples sistemas de respuesta puedan escuchar una o varias fuentes de peligro simultáneamente.
- Debe garantizarse que la adición de un nuevo tipo de dispositivo de respuesta no requiera modificaciones en el código de los sensores.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorHumo.java`
- `SensorHumo.java`
- `CentralAlarmas.java`
- `Rociadores.java`
- `Conserjeria.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        SensorHumo piso1 = new SensorHumo("Piso 1");
        SensorHumo piso2 = new SensorHumo("Piso 2");
        CentralAlarmas central = new CentralAlarmas();
        piso1.suscribir(central);
        piso2.suscribir(central);
        piso1.suscribir(new Rociadores());
        piso1.suscribir(new Conserjeria());
        piso1.detectarHumo();
        piso2.detectarHumo();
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
La detección y las respuestas físicas se simulan por consola.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio05__Main.png)

```text
Alarma activada en Piso 1
Rociadores activados en Piso 1
Conserjería avisada: Piso 1
Alarma activada en Piso 2
```
