# Ejercicio 8: Refactorización hacia Inyección de Dependencias

## Objetivo
Refactorizar un diseño rígido basado en Singleton acoplado hacia un patrón donde la única instancia sea gestionada y provista mediante principios de inversión de dependencias.

## Consigna
- Mantener la restricción de que exista una única instancia de la pasarela de pago en todo el ciclo de vida del proceso.
- Permitir que los componentes que consumen el servicio reciban la instancia a través de constructores en lugar de invocar llamadas estáticas rígidas dentro de su lógica interna.

### Restricciones técnicas
- La clase de la pasarela de pago debe conservar su control interno de instancia única, pero debe diseñarse para interoperar correctamente con esquemas de diseño limpios.
- Ninguna clase consumidora debe instanciar directamente la pasarela ni depender de llamadas globales acopladas en su interior.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `ServicioPago.java`: clase utilizada por el programa.
- `Pasarela.java`: clase utilizada por el programa.
- `Tienda.java`: clase utilizada por el programa.

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        ServicioPago pasarela = Pasarela.obtenerInstancia();
        new Tienda(pasarela).comprar(1250);
        ServicioPago doble = importe -> {
            System.out.println("Pago de prueba: " + importe);
            return true;
        } ;
        System.out.println("Prueba aislada: " + new Tienda(doble).comprar(10));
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio08__Main.png)

```text
Pago simulado: 1250.0
Pago de prueba: 10.0
Prueba aislada: true
```

Las fechas y el orden de operaciones concurrentes pueden variar.
