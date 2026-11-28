# Ejercicio 4: Sistema de Alertas de Stock Bajo para Comercio Electrónico

## Objetivo
Diseñar un Observer funcional que gestione un estado interno dinámico con reglas de negocio condicionales y notificaciones selectivas.

## Consigna
- Permitir disminuir la cantidad en stock de un producto a través de operaciones de venta simuladas.
- Evaluar el umbral crítico tras cada modificación y notificar exclusivamente a los departamentos interesados cuando se cumpla la condición de stock bajo.

### Restricciones técnicas
- El producto sujeto debe encapsular los datos de inventario y protegerlos contra modificaciones externas no autorizadas.
- La implementación debe permitir que los observadores decidan qué acción tomar basándose en los datos recibidos durante la notificación.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorStock.java`
- `Producto.java`
- `Compras.java`
- `Marketing.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Producto producto = new Producto("Teclado", 10, 5);
        producto.suscribir(new Compras());
        producto.suscribir(new Marketing());
        producto.vender(3);
        producto.vender(4);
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

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio04__Main.png)

```text
Stock actual: 7
Stock actual: 3
Compras: reponer Teclado, quedan 3
Marketing: revisar campaña de Teclado, quedan 3
```
