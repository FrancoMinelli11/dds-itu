# Ejercicio 6: Panel de Cotizaciones Bursátiles en Tiempo Real

## Objetivo
Manejar la propagación eficiente de datos numéricos frecuentes mediante un punto centralizado de notificación basada en eventos.

## Consigna
- Actualizar el precio de un activo financiero y calcular su variación porcentual respecto al valor anterior.
- Enviar el nuevo valor de cotización a todos los paneles de inversores suscritos de manera inmediata.

### Restricciones técnicas
- Los paneles observadores deben recibir el objeto de cotización actualizado o los datos primitivos necesarios para redibujar sus componentes sin sobrecargar la memoria.
- La gestión de la lista de suscriptores debe ser segura ante modificaciones concurrentes durante el envío de datos.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorCotizacion.java`
- `Accion.java`
- `Grafico.java`
- `Tabla.java`
- `AlertaVolatilidad.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Accion activo = new Accion("Acción ABC", 100);
        activo.suscribir(new Grafico());
        activo.suscribir(new Tabla());
        activo.suscribir(new AlertaVolatilidad());
        activo.actualizarPrecio(110);
        activo.actualizarPrecio(112);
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
Los valores bursátiles son ficticios. La lista de observadores admite cambios durante la notificación.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio06__Main.png)

```text
Gráfico: Acción ABC = 110.0, variación 10.0%
Tabla: Acción ABC = 110.0
Alerta de volatilidad: Acción ABC
Gráfico: Acción ABC = 112.0, variación 1.8181818181818181%
Tabla: Acción ABC = 112.0
```
