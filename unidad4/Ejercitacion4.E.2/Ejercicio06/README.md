# Ejercicio 6: Panel Financiero de Variación de Divisas

## Objetivo
Manejar la propagación eficiente de datos numéricos frecuentes mediante un punto centralizado de notificación basada en eventos.

## Consigna
- Actualizar el valor de cotización de una divisa específica y calcular su diferencia porcentual respecto al ciclo anterior.
- Enviar la nueva estructura de datos de cotización a todos los paneles de inversores suscritos de manera inmediata.

### Restricciones técnicas
- Los paneles observadores deben recibir el objeto de cotización actualizado o los parámetros necesarios para redibujar sus interfaces sin sobrecargar los recursos del sistema.
- La gestión de la lista de suscriptores debe prevenir errores ante modificaciones simultáneas durante el proceso de notificación.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorCotizacion.java`
- `Divisa.java`
- `GraficoTendencia.java`
- `TablaConversion.java`
- `AlarmaLimite.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Divisa activo = new Divisa("Dólar", 100);
        activo.suscribir(new GraficoTendencia());
        activo.suscribir(new TablaConversion());
        activo.suscribir(new AlarmaLimite());
        activo.actualizarPrecio(110);
        activo.actualizarPrecio(112);
        Divisa euro = new Divisa("Euro", 120);
        euro.suscribir(new TablaConversion());
        euro.actualizarPrecio(126);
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
Las cotizaciones son ficticias. La lista de observadores admite cambios durante la notificación.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio06__Main.png)

```text
Gráfico: Dólar = 110.0, variación 10.0%
Tabla: Dólar = 110.0
Alarma de límite: Dólar
Gráfico: Dólar = 112.0, variación 1.8181818181818181%
Tabla: Dólar = 112.0
Tabla: Euro = 126.0
```
