# Ejercicio 8: Refactorización de Código Acoplado hacia Bus de Eventos

## Objetivo
Refactorizar un diseño acoplado basado en dependencias directas hacia un patrón Observer basado en interfaces abstractas e inversión de control.

## Consigna
- Eliminar las referencias directas y llamadas fijas a servicios específicos dentro de la lógica de modificación del inventario.
- Proveer una estructura basada en eventos donde el producto actúe como sujeto observable y los módulos externos actúen como observadores independientes.

### Restricciones técnicas
- La clase de inventario debe conservar únicamente la responsabilidad de gestionar su propio stock y notificar a su lista abstracta de oyentes.
- Ninguna clase consumidora o de negocio debe conocer los detalles concretos de los módulos que reciben las actualizaciones de stock.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorInventario.java`
- `Inventario.java`
- `Facturacion.java`
- `Estadisticas.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Inventario inventario = new Inventario("Mouse", 20);
        inventario.suscribir(new Facturacion());
        inventario.suscribir(new Estadisticas());
        inventario.vender(3);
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

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio08__Main.png)

```text
Facturación: venta de Mouse, stock 17
Estadísticas: Mouse, stock 17
```
