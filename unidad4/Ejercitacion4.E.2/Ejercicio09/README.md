# Ejercicio 9: Motor Asíncrono de Eventos para Monitoreo de Servidores

## Objetivo
Diseñar un reto avanzado que combine el patrón Observer con un bus de eventos centralizado, gestión de tipos de mensajes y control eficiente de suscripciones bajo alta concurrencia.

## Consigna
- Permitir que los nodos del sistema publiquen eventos estructurados conteniendo un código de severidad y un cuerpo de datos descriptivo.
- Despachar el evento publicado exclusivamente a los observadores que se hayan registrado para escuchar esa categoría específica de incidencia.

### Restricciones técnicas
- El bus de eventos debe gestionar estructuras de datos indexadas por tipo de alerta para optimizar el enrutamiento de los mensajes.
- La implementación debe ser robusta ante excepciones lanzadas por observadores individuales para evitar que un fallo en un oyente interrumpa la notificación a los demás componentes.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Evento.java`
- `ObservadorEvento.java`
- `Servicio.java`
- `BusEventos.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        try (BusEventos bus = new BusEventos()) {
            bus.suscribir("CRITICA", new Servicio("Servicio A"));
            bus.suscribir("CRITICA", evento -> { throw new IllegalStateException("fallo simulado"); });
            bus.suscribir("CRITICA", new Servicio("Servicio B"));
            bus.suscribir("AVISO", new Servicio("Otro servicio"));
            bus.publicar(new Evento("CRITICA", "CPU al 90%")).join();
            bus.publicar(new Evento("AVISO", "Segundo evento")).join();
        }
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
Las alertas y los servicios son simulados. Las notificaciones se ejecutan en un grupo de hilos y su orden puede variar.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio09__Main.png)

```text
Error en un observador: fallo simulado
Servicio A recibió CRITICA: CPU al 90%
Servicio B recibió CRITICA: CPU al 90%
Otro servicio recibió AVISO: Segundo evento
```
