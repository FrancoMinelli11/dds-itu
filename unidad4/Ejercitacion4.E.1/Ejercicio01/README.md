# Ejercicio 1: Notificador de Cambio de Temperatura

## Objetivo
Comprender la estructura básica y el propósito fundamental del patrón Observer mediante la relación de uno a muchos entre un sujeto observable y sus observadores dependientes.

## Consigna
- Permitir registrar y desvincular pantallas u otros dispositivos interesados en recibir los cambios meteorológicos.
- Notificar automáticamente a todos los dispositivos suscritos cada vez que se actualice el valor de la temperatura en el sensor principal.

### Restricciones técnicas
- El sujeto observable debe mantener una colección interna genérica de observadores sin conocer los detalles de implementación de cada dispositivo visual.
- Los observadores deben implementar una interfaz común que declare el método de recepción de la actualización.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorTemperatura.java`
- `SensorTemperatura.java`
- `PantallaPrincipal.java`
- `PantallaPasillo.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        SensorTemperatura sensor = new SensorTemperatura();
        PantallaPrincipal principal = new PantallaPrincipal();
        PantallaPasillo pasillo = new PantallaPasillo();
        sensor.suscribir(principal);
        sensor.suscribir(pasillo);
        sensor.cambiarTemperatura(23.5);
        sensor.desuscribir(pasillo);
        sensor.cambiarTemperatura(24.0);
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

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio01__Main.png)

```text
Pantalla principal: 23.5 °C
Pantalla del pasillo: 23.5 °C
Pantalla principal: 24.0 °C
```
