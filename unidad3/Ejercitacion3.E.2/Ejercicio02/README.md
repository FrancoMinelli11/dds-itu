# Ejercicio 2: Creador de Conexiones a Repositorios de Archivos

## Objetivo
Aplicar el patrón Factory Method para encapsular la lógica de selección y construcción de objetos con interfaces similares pero comportamientos subyacentes distintos.

## Consigna
- Proveer una interfaz de almacenamiento genérica que declare métodos para guardar y recuperar archivos.
- Implementar creadores específicos para almacenamiento local y almacenamiento en la nube que devuelvan su respectivo conector configurado.

### Restricciones técnicas
- La lógica que decide qué creador instanciar debe estar separada de la lógica de negocio que gestiona los archivos.
- Cada creador concreto debe sobrescribir el método de fábrica de la clase base para retornar el conector adecuado.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Almacenamiento.java`
- `AlmacenamientoLocal.java`
- `AlmacenamientoNube.java`
- `CreadorAlmacenamiento.java`
- `CreadorLocal.java`
- `CreadorNube.java`
- `Selector.java`
- `GestorArchivos.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        new GestorArchivos(Selector.seleccionar("local")).probar();
        new GestorArchivos(Selector.seleccionar("nube")).probar();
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
El almacenamiento local guarda archivos en la carpeta `archivos-locales` del directorio de trabajo. El almacenamiento en la nube se simula en memoria durante la ejecución.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio02__Main.png)

```text
contenido de ejemplo
contenido de ejemplo
```
