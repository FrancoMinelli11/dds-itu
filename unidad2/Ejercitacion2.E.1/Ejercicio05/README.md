# Ejercicio 5: Administrador de Dispositivos de Hardware Únicos

## Objetivo
Controlar el acceso seguro a recursos físicos exclusivos de un sistema mediante restricciones arquitectónicas estrictas.

## Consigna
- Simular el envío de comandos de control al dispositivo físico y la lectura de su estado operacional actual.
- Permitir validar si el dispositivo se encuentra disponible antes de procesar una nueva instrucción.

### Restricciones técnicas
- La clase que representa al controlador de hardware debe impedir estrictamente cualquier intento de duplicación de su instancia en memoria.
- Debe garantizarse que cualquier módulo del sistema obtenga exactamente la misma referencia operativa del controlador.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Controlador.java`: clase utilizada por el programa.

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Controlador a = Controlador.INSTANCIA, b = Controlador.INSTANCIA;
        if (a.disponible()) a.enviar("MOVER");
        System.out.println("Estado: " + b.estado());
        System.out.println("Misma instancia: " + (a == b));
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio05__Main.png)

```text
Comando enviado al puerto simulado: MOVER
Estado: Disponible
Misma instancia: true
```

Las fechas y el orden de operaciones concurrentes pueden variar.
