# Ejercicio 9: Motor Avanzado de Eventos para Arquitectura de Microservicios Simulada

## Objetivo
Diseñar un reto avanzado que combine el patrón Observer con un bus de eventos centralizado, gestión de tipos de mensajes y control eficiente de suscripciones bajo alta concurrencia.

## Consigna
- Permitir que los servicios publiquen eventos estructurados conteniendo un identificador de tipo y un payload de datos.
- Despachar el evento publicado exclusivamente a los observadores que se hayan registrado para escuchar esa categoría específica de mensaje.

### Restricciones técnicas
- El bus de eventos debe gestionar diccionarios o listas indexadas por tipo de evento para optimizar la velocidad de enrutamiento.
- La implementación debe ser robusta ante excepciones lanzadas por observadores individuales para evitar que un fallo en un oyente interrumpa la notificación a los demás.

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
            bus.suscribir("PagoAprobado", new Servicio("Servicio A"));
            bus.suscribir("PagoAprobado", evento -> { throw new IllegalStateException("fallo simulado"); });
            bus.suscribir("PagoAprobado", new Servicio("Servicio B"));
            bus.suscribir("UsuarioRegistrado", new Servicio("Otro servicio"));
            bus.publicar(new Evento("PagoAprobado", "Pago de ejemplo")).join();
            bus.publicar(new Evento("UsuarioRegistrado", "Segundo evento")).join();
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
Los servicios son simulados. Las notificaciones se ejecutan en un grupo de hilos y su orden puede variar.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio09__Main.png)

```text
Error en un observador: fallo simulado
Servicio A recibió PagoAprobado: Pago de ejemplo
Servicio B recibió PagoAprobado: Pago de ejemplo
Otro servicio recibió UsuarioRegistrado: Segundo evento
```
