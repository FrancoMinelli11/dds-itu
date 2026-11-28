# Ejercicio 10: Sistema Empresarial de Notificación de Riesgos y Cumplimiento Legal

## Objetivo
Desarrollar un Observer robusto de grado empresarial que combine seguridad estricta, trazabilidad de eventos críticos y protección contra fallos en cascada durante la notificación.

## Consigna
- Registrar y disparar cambios en el perfil de riesgo de un cliente asegurando la ejecución secuencial y controlada de todos los observadores regulatorios obligatorios.
- Generar un registro inmutable de qué observadores fueron notificados exitosamente y cuáles reportaron incidencias de procesamiento.

### Restricciones técnicas
- La arquitectura del sujeto observable debe implementar un mecanismo de aislamiento de errores (try-catch por observador) para asegurar que la falla de un sistema regulatorio no bloquee la ejecución de los demás.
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
        gestor.suscribir(new SistemaRegulatorio("Cumplimiento legal", false));
        gestor.suscribir(new SistemaRegulatorio("Prevención de lavado", true));
        gestor.suscribir(new SistemaRegulatorio("Reportes regulatorios", false));
        Thread primero = new Thread(() -> gestor.cambiarRiesgo("Cliente A", "ALTO"));
        Thread segundo = new Thread(() -> gestor.cambiarRiesgo("Cliente B", "MEDIO"));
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
Simulación en memoria: no es un sistema de cumplimiento real ni persiste registros. Cada cambio procesa los observadores secuencialmente; los cambios concurrentes se serializan.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio10__Main.png)

```text
Cumplimiento legal procesó Cliente A: ALTO
Reportes regulatorios procesó Cliente A: ALTO
Cumplimiento legal procesó Cliente B: MEDIO
Reportes regulatorios procesó Cliente B: MEDIO
Auditoría:
2026-11-27T21:13:53.991871400Z | Cliente A | ALTO | Cumplimiento legal | OK
2026-11-27T21:13:53.992774Z | Cliente A | ALTO | Prevención de lavado | ERROR: Error simulado
2026-11-27T21:13:53.992774Z | Cliente A | ALTO | Reportes regulatorios | OK
2026-11-27T21:13:53.993464200Z | Cliente B | MEDIO | Cumplimiento legal | OK
2026-11-27T21:13:53.993464200Z | Cliente B | MEDIO | Prevención de lavado | ERROR: Error simulado
2026-11-27T21:13:53.993464200Z | Cliente B | MEDIO | Reportes regulatorios | OK
```
