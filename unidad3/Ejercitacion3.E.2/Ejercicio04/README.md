# Ejercicio 4: Fábrica de Generadores de Facturas Comerciales

## Objetivo
Diseñar un Factory Method que gestione la creación de componentes generadores de documentos aplicando reglas de negocio específicas por formato.

## Consigna
- Permitir la generación de comprobantes detallando importes y subtotales en formato PDF y formato de Ticket.
- Asegurar que cada generador implemente una validación previa de los datos monetarios antes de emitir el comprobante.

### Restricciones técnicas
- El sistema creador base debe definir un método de fábrica que combine la validación interna con la creación del objeto generador concreto.
- Las clases de generación concreta deben encapsular por completo la lógica de formato correspondiente.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Factura.java`
- `FacturaPDF.java`
- `Ticket.java`
- `CreadorFactura.java`
- `CreadorFacturaPDF.java`
- `CreadorTicket.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        CreadorFactura uno = new CreadorFacturaPDF();
        CreadorFactura dos = new CreadorTicket();
        uno.emitir("Venta de libros", 1000);
        dos.emitir("Venta de libros", 1000);
        try { uno.emitir("Dato inválido", -1); }
        catch (IllegalArgumentException e) { System.out.println("Datos inválidos rechazados"); }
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
Los documentos y la tasa del 21 % son ejemplos didácticos; no se genera un PDF real ni un comprobante fiscal.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio04__Main.png)

```text
PDF simulado | Concepto: Venta de libros | Subtotal: 1000.0
Impuesto de ejemplo (21%): 210.0 | Total: 1210.0
Ticket | Concepto: Venta de libros | Subtotal: 1000.0
Impuesto de ejemplo (21%): 210.0 | Total: 1210.0
Datos inv�lidos rechazados
```
