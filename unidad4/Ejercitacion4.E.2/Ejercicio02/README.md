# Ejercicio 2: Indicador de Estado de Conexión de Red

## Objetivo
Aplicar el patrón Observer para desacoplar la fuente de estado de red de sus múltiples representaciones visuales independientes.

## Consigna
- Permitir cambiar el estado de la conexión de red (Conectado, Desconectado, Intermitente) mediante un método del monitor.
- Actualizar de manera automática y simultánea al icono visual y al texto de estado cuando la condición de la red cambie.

### Restricciones técnicas
- Los componentes visuales no deben realizar consultas periódicas al monitor de red, sino reaccionar pasivamente a las notificaciones emitidas.
- El monitor observable debe encapsular la gestión de su lista de suscriptores de forma segura.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorRed.java`
- `MonitorRed.java`
- `IconoRed.java`
- `BarraEstado.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        MonitorRed red = new MonitorRed();
        red.suscribir(new IconoRed());
        red.suscribir(new BarraEstado());
        red.cambiarEstado("Conectado");
        red.cambiarEstado("Intermitente");
        red.cambiarEstado("Desconectado");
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

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio02__Main.png)

```text
Icono: Conectado
Estado de red: Conectado
Icono: Intermitente
Estado de red: Intermitente
Icono: Desconectado
Estado de red: Desconectado
```
