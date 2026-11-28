# Ejercicio 4: Fábrica de Exportadores de Reportes Financieros

## Objetivo
Diseñar un Factory Method que gestione la creación de componentes generadores de reportes aplicando reglas de negocio específicas por formato.

## Consigna
- Permitir la generación de reportes estructurados con encabezados y datos tabulares en formato PDF y CSV.
- Asegurar que cada exportador implemente una validación previa de los datos financieros antes de realizar la exportación efectiva.

### Restricciones técnicas
- El sistema creador base debe definir un método plantilla o de fábrica que combine la validación interna con la creación del objeto exportador concreto.
- Las clases de exportación concreta deben encapsular por completo la librería o lógica de formato correspondiente.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Reporte.java`
- `ReportePDF.java`
- `ReporteCSV.java`
- `CreadorReporte.java`
- `CreadorReportePDF.java`
- `CreadorReporteCSV.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        CreadorReporte uno = new CreadorReportePDF();
        CreadorReporte dos = new CreadorReporteCSV();
        uno.emitir("Ventas mensuales", 1000);
        dos.emitir("Ventas mensuales", 1000);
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
El exportador CSV crea `reporte.csv` en el directorio de trabajo. La salida PDF se representa en consola; no genera un PDF real.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio04__Main.png)

```text
PDF simulado | Concepto: Ventas mensuales | Subtotal: 1000.0
CSV generado: reporte.csv
Datos inv�lidos rechazados
```
