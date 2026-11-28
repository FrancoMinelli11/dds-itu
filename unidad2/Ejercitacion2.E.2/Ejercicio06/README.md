# Ejercicio 6: Configuración General de un Hospital

## Objetivo
Aplicar Singleton con inicialización diferida para compartir parámetros generales de una aplicación.

## Consigna
- Consultar y modificar el nombre del hospital, el horario de apertura y cierre y la duración de los turnos.
- Acceder a los parámetros desde recepción y consultorios.
- Reflejar los cambios inmediatamente en ambos módulos.

### Restricciones técnicas
- La instancia debe crearse únicamente cuando se solicite por primera vez.
- La clase debe impedir su instanciación directa desde los módulos.
- La duración de los turnos debe ser positiva y el horario de cierre posterior al de apertura.
- Se debe demostrar que las consultas posteriores no construyen nuevas instancias.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Configuracion.java`: clase utilizada por el programa.

## Código Main.java
```java
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("Antes de solicitar la configuracion");
        Configuracion recepcion=Configuracion.obtenerInstancia();
        Configuracion consultorios=Configuracion.obtenerInstancia();
        System.out.println("Recepcion: " + recepcion);
        recepcion.configurar("Hospital Municipal",LocalTime.of(7,0),LocalTime.of(20,0),20);
        System.out.println("Consultorios: " + consultorios);
        System.out.println("Misma instancia: " + (recepcion==consultorios));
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio06__Main.png)

```text
Antes de solicitar la configuracion
Configuracion creada
Recepcion: Hospital Central 08:00-18:00, turnos 30 min
Consultorios: Hospital Municipal 07:00-20:00, turnos 20 min
Misma instancia: true
```

Las fechas y el orden de operaciones concurrentes pueden variar.
