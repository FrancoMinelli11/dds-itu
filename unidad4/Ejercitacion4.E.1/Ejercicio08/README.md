# Ejercicio 8: Refactorización de Código Acoplado hacia el Patrón Observer

## Objetivo
Refactorizar un diseño acoplado basado en dependencias directas hacia un patrón Observer basado en interfaces abstractas e inversión de control.

## Consigna
- Eliminar las referencias directas y llamadas fijas a servicios específicos dentro de la lógica de cambio de estado de la tarea.
- Proveer una estructura basada en eventos donde la tarea actúe como sujeto observable y los módulos externos actúen como observadores independientes.

### Restricciones técnicas
- La clase tarea debe conservar únicamente la responsabilidad de gestionar su propio estado y notificar a su lista abstracta de oyentes.
- Ninguna clase consumidora o de negocio debe conocer los detalles concretos de los módulos que reciben las actualizaciones.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorTarea.java`
- `Tarea.java`
- `NotificadorCorreo.java`
- `Estadisticas.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Tarea tarea = new Tarea("Preparar informe");
        tarea.suscribir(new NotificadorCorreo());
        tarea.suscribir(new Estadisticas());
        tarea.cambiarEstado("terminada");
    }
}
```

## Ejecutar en IntelliJ IDEA
Abrí esta carpeta como proyecto y ejecutá `Main`. Si abrís todo el repositorio, seleccioná el módulo correspondiente.

## Ejecutar en consola
Desde esta carpeta, con JDK 17:
```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio08__Main.png)

```text
Correo simulado: Preparar informe está terminada
Estadísticas: tarea Preparar informe cambió a terminada
```
