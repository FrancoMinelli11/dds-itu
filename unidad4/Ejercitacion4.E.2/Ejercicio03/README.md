# Ejercicio 3: Marcador de Puntuación para Videojuego Sencillo

## Objetivo
Utilizar el patrón Observer para canalizar eventos de cambio de puntuación hacia múltiples receptores independientes de manera ordenada.

## Consigna
- Disparar una actualización cada vez que el jugador sume puntos al destruir un obstáculo o recolectar un objeto.
- Enviar el valor numérico actualizado de manera simultánea al componente visual de juego y al sistema de récords registrados como oyentes.

### Restricciones técnicas
- La lógica de puntuación del juego no debe contener llamadas directas a las clases de renderizado de pantalla o persistencia de récords.
- La suscripción y desuscripción de los componentes oyentes debe poder realizarse de forma dinámica durante la ejecución.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorPuntaje.java`
- `Juego.java`
- `PantallaJuego.java`
- `HistorialRecords.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Juego juego = new Juego();
        PantallaJuego pantalla = new PantallaJuego();
        HistorialRecords records = new HistorialRecords();
        juego.suscribir(pantalla);
        juego.suscribir(records);
        juego.sumarPuntos(100);
        juego.sumarPuntos(50);
        juego.desuscribir(pantalla);
        juego.sumarPuntos(25);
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
El historial se conserva en memoria durante la ejecución.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio03__Main.png)

```text
Puntuación en pantalla: 100
Récord registrado: 100
Puntuación en pantalla: 150
Récord registrado: 150
Récord registrado: 175
```
