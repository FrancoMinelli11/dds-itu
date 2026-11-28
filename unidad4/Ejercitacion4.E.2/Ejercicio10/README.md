# Ejercicio 10: Sistema Empresarial de Cumplimiento Normativo y Auditoría de Riesgos

## Objetivo
Desarrollar un Observer robusto de grado empresarial que combine seguridad estricta, trazabilidad de eventos críticos y protección contra fallos en cascada durante la notificación.

## Consigna
- Registrar y disparar modificaciones en el nivel de riesgo de una cuenta asegurando la ejecución secuencial y controlada de todos los observadores regulatorios obligatorios.
- Generar un registro inmutable de qué entidades fueron notificadas exitosamente y cuáles reportaron incidencias de procesamiento durante la auditoría.

### Restricciones técnicas
- La arquitectura del sujeto observable debe implementar un mecanismo de aislamiento de errores por cada observador para asegurar que la falla de un sistema regulatorio no bloquee la ejecución de los demás.
- La gestión interna de la lista de observadores debe ser completamente segura ante entornos de ejecución multihilo complejos.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorRiesgo.java`
- `SistemaRegulatorio.java`
- `RegistroAuditoria.java`
- `GestorRiesgo.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws InterruptedException {
        GestorRiesgo gestor = new GestorRiesgo();
        gestor.suscribir(new SistemaRegulatorio("Prevención de lavado", false));
        gestor.suscribir(new SistemaRegulatorio("Análisis legal", true));
        gestor.suscribir(new SistemaRegulatorio("Organismos regulatorios", false));
        Thread primero = new Thread(() -> gestor.cambiarRiesgo("Cuenta A", "ALTO"));
        Thread segundo = new Thread(() -> gestor.cambiarRiesgo("Cuenta B", "MEDIO"));
        primero.start();
        segundo.start();
        primero.join();
        segundo.join();
        System.out.println("Auditoría:");
        gestor.getAuditoria().forEach(System.out::println);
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
Simulación en memoria: no es un sistema regulatorio real ni persiste registros. Cada cambio procesa los observadores secuencialmente; los cambios concurrentes se serializan.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio10__Main.png)

```text
Prevención de lavado procesó Cuenta A: ALTO
Organismos regulatorios procesó Cuenta A: ALTO
Prevención de lavado procesó Cuenta B: MEDIO
Organismos regulatorios procesó Cuenta B: MEDIO
Auditoría:
2026-11-27T21:14:01.663284900Z | Cuenta A | ALTO | Prevención de lavado | OK
2026-11-27T21:14:01.663284900Z | Cuenta A | ALTO | Análisis legal | ERROR: Error simulado
2026-11-27T21:14:01.663284900Z | Cuenta A | ALTO | Organismos regulatorios | OK
2026-11-27T21:14:01.664116100Z | Cuenta B | MEDIO | Prevención de lavado | OK
2026-11-27T21:14:01.664116100Z | Cuenta B | MEDIO | Análisis legal | ERROR: Error simulado
2026-11-27T21:14:01.664116100Z | Cuenta B | MEDIO | Organismos regulatorios | OK
```
