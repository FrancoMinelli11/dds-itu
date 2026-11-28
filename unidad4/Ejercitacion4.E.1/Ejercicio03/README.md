# Ejercicio 3: Registro Automático de Auditoría por Consola

## Objetivo
Utilizar el patrón Observer para canalizar eventos de negocio hacia múltiples receptores independientes de manera ordenada.

## Consigna
- Disparar un evento de auditoría cada vez que un empleado sea modificado en el sistema central.
- Enviar el mensaje de auditoría de manera simultánea al módulo de consola y al módulo de archivos registrados como oyentes.

### Restricciones técnicas
- La lógica de negocio del empleado no debe contener llamadas directas a las clases de escritura en archivo o consola.
- La suscripción y desuscripción de los auditores debe poder realizarse dinámicamente durante la ejecución del programa.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorAuditoria.java`
- `Empleado.java`
- `AuditorConsola.java`
- `AuditorArchivo.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Empleado empleado = new Empleado("Ana");
        AuditorConsola consola = new AuditorConsola();
        AuditorArchivo archivo = new AuditorArchivo();
        empleado.suscribir(consola);
        empleado.suscribir(archivo);
        empleado.modificarPuesto("Analista");
        empleado.desuscribir(archivo);
        empleado.modificarPuesto("Coordinadora");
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

## Aclaración
La ejecución agrega registros a `auditoria.log` en el directorio de trabajo.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio03__Main.png)

```text
Auditoría: Empleado Ana: nuevo puesto Analista
Evento guardado en auditoria.log
Auditoría: Empleado Ana: nuevo puesto Coordinadora
```
