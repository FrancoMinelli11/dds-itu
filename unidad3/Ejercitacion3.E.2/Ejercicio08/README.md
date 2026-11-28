# Ejercicio 8: Refactorización de Código Condicional hacia Factory Method

## Objetivo
Refactorizar un diseño acoplado basado en estructuras condicionales rígidas hacia un patrón Factory Method basado en polimorfismo e inversión de control.

## Consigna
- Eliminar las estructuras condicionales de instanciación directa en la lógica de procesamiento principal.
- Proveer una jerarquía de clases creadoras que resuelvan la selección y construcción del importador adecuado de forma transparente.

### Restricciones técnicas
- Las clases consumidoras de los servicios de importación deben recibir las factorías o los productos mediante interfaces limpias, sin conocer los nombres de las clases concretas.
- La solución debe cumplir estrictamente con el principio de responsabilidad única separando la lógica de selección de la lógica de lectura de datos.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Importador.java`
- `CreadorImportador.java`
- `ImportadorCSV.java`
- `CreadorCSV.java`
- `ImportadorXML.java`
- `CreadorXML.java`
- `ImportadorJSON.java`
- `CreadorJSON.java`
- `Selector.java`
- `Procesador.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Selector selector = new Selector();
        for (String formato : new String[]{"CSV", "XML", "JSON"}) {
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
La lectura de los formatos se simula; no interpreta archivos reales.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio08__Main.png)

```text
CSV: procesando datos de ejemplo
XML: procesando datos de ejemplo
JSON: procesando datos de ejemplo
```
