# Ejercicio 6: Gestor de Temas y Apariencia Visual

## Objetivo
Manejar la propagación de estados globales de la interfaz mediante un punto centralizado de acceso.

## Consigna
- Mantener el estado actual del tema visual de la aplicación (Claro u Oscuro).
- Permitir cambiar el tema activo y consultar su valor desde cualquier vista o componente visual.

### Restricciones técnicas
- La clase gestora de temas debe implementar el patrón Singleton asegurando que el estado visual no se fragmente entre diferentes vistas o ventanas.
- Los atributos de configuración de colores deben ser modificables únicamente a través de métodos controlados de la clase única.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Tema.java`: clase utilizada por el programa.
- `GestorTema.java`: clase utilizada por el programa.

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        GestorTema vista1 = GestorTema.obtenerInstancia(), vista2 = GestorTema.obtenerInstancia();
        System.out.println("Vista 1: " + vista1.colores());
        vista1.cambiar(Tema.OSCURO);
        System.out.println("Vista 2: " + vista2.consultar() + " - " + vista2.colores());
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio06__Main.png)

```text
Vista 1: fondo blanco, texto negro
Vista 2: OSCURO - fondo negro, texto blanco
```

Las fechas y el orden de operaciones concurrentes pueden variar.
