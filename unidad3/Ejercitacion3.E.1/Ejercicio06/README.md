# Ejercicio 6: Factoría de Métodos de Pago para Comercio Electrónico

## Objetivo
Manejar la propagación y creación dinámica de servicios de procesamiento financiero mediante un punto centralizado y polimórfico.

## Consigna
- Procesar pagos aplicando las reglas de recargo o validación particulares de cada medio seleccionado por el cliente.
- Permitir que el sistema elija y construya la pasarela de pago adecuada basándose en los datos de la orden de compra.

### Restricciones técnicas
- Las pasarelas de pago concretas deben implementar una interfaz común de cobro que devuelva un comprobante de transacción.
- La factoría encargada de instanciar el método de pago debe validar que el monto cumpla con los requisitos mínimos de la pasarela seleccionada.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Pago.java`
- `Tarjeta.java`
- `Transferencia.java`
- `Monedero.java`
- `CreadorPago.java`
- `CreadorTarjeta.java`
- `CreadorTransferencia.java`
- `CreadorMonedero.java`
- `Selector.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        double monto = 1000;
        for (String tipo : new String[]{"tarjeta", "transferencia", "monedero"}) {
            Pago pago = Selector.seleccionar(tipo).crear(monto);
            System.out.println(pago.cobrar(monto));
        }
        try { Selector.seleccionar("tarjeta").crear(0); }
        catch (IllegalArgumentException e) { System.out.println("Monto inválido rechazado"); }
    }
}
```

## Ejecutar en IntelliJ IDEA
Abrí esta carpeta como proyecto y ejecutá `Main`. Si abrís todo el repositorio, seleccioná el módulo de este ejercicio.

## Ejecutar en consola
Desde esta carpeta, con JDK 17:
```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Aclaración
Las tasas y los comprobantes son simulados.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio06__Main.png)

```text
Tarjeta: comprobante simulado, total $1050.0
Transferencia: comprobante simulado, total $1000.0
Monedero: comprobante simulado, total $1020.0
Monto inv�lido rechazado
```
