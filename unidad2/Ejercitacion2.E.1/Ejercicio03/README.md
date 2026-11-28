# Ejercicio 3: Registro de Eventos (Logger) Básico

## Objetivo
Utilizar el patrón Singleton para canalizar la escritura concurrente hacia un recurso de salida compartido de manera ordenada.

## Consigna
- Ofrecer métodos públicos para registrar mensajes indicando su nivel de severidad (INFO, WARNING, ERROR).
- Consignar cada mensaje añadiendo una marca de tiempo automática antes de volcarlo al almacenamiento o consola.

### Restricciones técnicas
- El mecanismo de escritura debe ser gestionado exclusivamente por una clase con control estricto de su ciclo de vida único.
- El cliente debe invocar la función de registro mediante una interfaz estática o referencia única sin instanciar la clase de manera directa.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Nivel.java`: clase utilizada por el programa.
- `Logger.java`: clase utilizada por el programa.

## Código Main.java
```java
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Logger log = Logger.obtenerInstancia();
        log.registrar(Nivel.INFO,"Aplicacion iniciada");
        log.registrar(Nivel.WARNING,"Espacio reducido");
        log.registrar(Nivel.ERROR,"Operacion fallida");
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

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.1__Ejercicio03__Main.png)

```text
2026-11-27T17:39:02.393913800 [INFO] Aplicacion iniciada
2026-11-27T17:39:02.407424400 [WARNING] Espacio reducido
2026-11-27T17:39:02.407424400 [ERROR] Operacion fallida
```

Las fechas y el orden de operaciones concurrentes pueden variar.
