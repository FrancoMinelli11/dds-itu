# Ejercicio 5: Generador de Enemigos para Videojuego de Acción

## Objetivo
Controlar la creación de jerarquías de objetos complejos con configuraciones iniciales diferenciadas mediante factorías especializadas.

## Consigna
- Instanciar enemigos con atributos de salud, daño de ataque y velocidad específicos según el tipo seleccionado.
- Proveer un método de fábrica que construya el enemigo y le asigne automáticamente su comportamiento táctico inicial.

### Restricciones técnicas
- La lógica de asignación de atributos iniciales debe residir dentro de las subclases creadoras o de los productos concretos, evitando bloques condicionales en el cliente.
- El código cliente debe solicitar la creación del enemigo únicamente indicando el tipo deseado a la estructura creadora.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Enemigo.java`
- `CreadorEnemigo.java`
- `CreadorSoldado.java`
- `CreadorDrone.java`
- `Selector.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Selector selector = new Selector();
        selector.crear("soldado").mostrar();
        selector.crear("drone").mostrar();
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

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio05__Main.png)

```text
Soldado | vida: 100 | ataque: 20 | velocidad: 4 | tactica: Cobertura
Drone | vida: 70 | ataque: 15 | velocidad: 9 | tactica: Vigilancia a�rea
```
