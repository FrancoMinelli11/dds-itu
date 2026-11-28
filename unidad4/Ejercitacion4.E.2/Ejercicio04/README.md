# Ejercicio 4: Sistema de Alertas de Precio en Lista de Deseos

## Objetivo
Diseñar un Observer funcional que gestione un estado interno dinámico con reglas de negocio condicionales y notificaciones selectivas.

## Consigna
- Permitir modificar el precio actual de un producto mediante operaciones de actualización en el catálogo.
- Evaluar si el nuevo precio es inferior al registrado previamente y notificar exclusivamente a los canales vinculados a ese artículo.

### Restricciones técnicas
- El producto observable debe encapsular los datos de valor comercial y protegerlos contra modificaciones externas no autorizadas.
- La implementación debe permitir que los observadores procesen los datos recibidos basándose en el porcentaje de rebaja aplicado.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorPrecio.java`
- `Producto.java`
- `Correo.java`
- `PanelWeb.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Producto producto = new Producto("Auriculares", 1000);
        producto.suscribir(new Correo());
        producto.suscribir(new PanelWeb());
        producto.cambiarPrecio(1200);
        producto.cambiarPrecio(900);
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

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio04__Main.png)

```text
Correo simulado: Auriculares cuesta 900.0, rebaja 25.0%
Panel: Auriculares bajó 25.0%
```
