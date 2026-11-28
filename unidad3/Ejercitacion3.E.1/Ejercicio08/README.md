# Ejercicio 8: Refactorización de Código Acoplado hacia Factory Method

## Objetivo
Refactorizar un diseño acoplado basado en estructuras condicionales rígidas hacia un patrón Factory Method basado en polimorfismo e inversión de control.

## Consigna
- Eliminar las estructuras condicionales de instanciación directa en la lógica de negocio principal.
- Proveer una jerarquía de clases creadoras que resuelvan la selección y construcción del comprensor adecuado de forma transparente.

### Restricciones técnicas
- Las clases consumidoras de los servicios de compresión deben recibir las factorías o los productos mediante interfaces limpias, sin conocer los nombres de las clases concretas.
- La solución debe cumplir estrictamente con el principio de responsabilidad única separando la lógica de selección de la lógica de compresión.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Compresor.java`
- `CreadorCompresor.java`
- `CompresorZIP.java`
- `CreadorZIP.java`
- `CompresorTAR.java`
- `CreadorTAR.java`
- `CompresorGZ.java`
- `CreadorGZ.java`
- `Selector.java`
- `Procesador.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Selector selector = new Selector();
        for (String formato : new String[]{"ZIP", "TAR", "GZ"}) {
            Procesador procesador = new Procesador(selector.seleccionar(formato));
            procesador.procesar("datos de ejemplo");
        }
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
Los formatos de compresión se simulan y no generan archivos comprimidos.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio08__Main.png)

```text
ZIP: procesando datos de ejemplo
TAR: procesando datos de ejemplo
GZ: procesando datos de ejemplo
```
