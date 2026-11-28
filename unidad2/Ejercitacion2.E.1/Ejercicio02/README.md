# Ejercicio 2: Gestor de Conexiones a Base de Datos Simple

## Objetivo
Aplicar el patrón Singleton para encapsular un recurso costoso y garantizar un punto único de control de acceso.

## Consigna
- Simular la apertura y el establecimiento de una única conexión física a la base de datos.
- Proveer métodos para ejecutar operaciones genéricas de consulta y actualización utilizando siempre la misma conexión activa.

### Restricciones técnicas
- El objeto gestor de conexiones no debe poder duplicarse ni instanciarse libremente desde diferentes módulos del código cliente.
- El estado actual de la conexión debe mantenerse sincronizado a través de la única instancia existente en todo momento.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Conexion.java`: clase utilizada por el programa.

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Conexion a = Conexion.obtenerInstancia(), b = Conexion.obtenerInstancia();
        a.consultar("SELECT * FROM usuarios");
        b.actualizar("UPDATE usuarios SET activo = true");
        System.out.println("Misma conexion: " + (a == b));
        a.cerrar();
        System.out.println("Activa: " + b.estaActiva());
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio02__Main.png)

```text
Conexion fisica simulada abierta
Consulta: SELECT * FROM usuarios
Actualizacion: UPDATE usuarios SET activo = true
Misma conexion: true
Activa: false
```

Las fechas y el orden de operaciones concurrentes pueden variar.
