# Ejercicio 5: Generador de Personajes para Videojuego de Rol

## Objetivo
Controlar la creación de jerarquías de objetos complejos con configuraciones iniciales diferenciadas mediante factorías especializadas.

## Consigna
- Instanciar personajes con atributos de vida, ataque y defensa específicos según la clase seleccionada.
- Proveer un método de fábrica que construya el personaje y le asigne automáticamente su arma inicial correspondiente.

### Restricciones técnicas
- La lógica de asignación de atributos iniciales debe residir dentro de las subclases creadoras o de los productos concretos, evitando bloques condicionales gigantescos en el cliente.
- El código cliente debe solicitar la creación del personaje únicamente indicando el tipo deseado a la estructura creadora.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Personaje.java`
- `CreadorPersonaje.java`
- `CreadorGuerrero.java`
- `CreadorMago.java`
- `CreadorArquero.java`
- `Selector.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Selector selector = new Selector();
        selector.crear("guerrero").mostrar();
        selector.crear("mago").mostrar();
        selector.crear("arquero").mostrar();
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

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio05__Main.png)

```text
Guerrero | vida: 150 | ataque: 25 | defensa: 20 | arma: Espada
Mago | vida: 80 | ataque: 35 | defensa: 8 | arma: Bast�n
Arquero | vida: 100 | ataque: 22 | defensa: 12 | arma: Arco
```
