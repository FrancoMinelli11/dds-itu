# Ejercicio 10: Sistema Empresarial de Emisión de Comprobantes Fiscales

## Objetivo
Desarrollar un Factory Method robusto de grado empresarial que combine seguridad estricta, validación de reglas fiscales complejas y protección contra errores de instanciación.

## Consigna
- Construir comprobantes fiscales electrónicos que incluyan códigos de autorización y sellos digitales generados según las leyes del país emisor.
- Validar la integridad de los datos tributarios antes de permitir que la factoría devuelva el documento fiscal listo para su transmisión.

### Restricciones técnicas
- La implementación de las factorías y sus productos debe ser completamente segura ante entornos multihilo y resistente a intentos de inyección de configuraciones inválidas.
- La estructura debe impedir la creación de documentos fiscales si los datos obligatorios de la jurisdicción no están presentes en el contexto de la solicitud.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Solicitud.java`
- `Comprobante.java`
- `FirmaDigital.java`
- `CreadorComprobante.java`
- `CreadorNorte.java`
- `CreadorSur.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Solicitud solicitud = new Solicitud("Ana Ejemplo", "ABC-123", 1000);
        CreadorComprobante creador = new CreadorNorte();
        Comprobante documento = creador.crear(solicitud);
        System.out.println(documento.getContenido());
        System.out.println("Código de ejemplo: " + documento.getCodigo());
        System.out.println("Firma RSA generada: " + !documento.getFirma().isEmpty());
        try { creador.crear(new Solicitud("", "", 1000)); }
        catch (IllegalArgumentException e) { System.out.println("Solicitud incompleta rechazada"); }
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
Ejemplo didáctico: usa jurisdicciones ficticias y una clave temporal. El código y la firma no son autorizaciones fiscales válidas, la clave pública no se conserva y el documento no está listo para transmisión real.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio10__Main.png)

```text
<documento jurisdiccion="Norte"><titular>Ana Ejemplo</titular><identificacion>ABC-123</identificacion><dato>1000.0</dato><codigo>2ed36080-e0d8-45b1-b1c3-51938761badf</codigo></documento>
C�digo de ejemplo: 2ed36080-e0d8-45b1-b1c3-51938761badf
Firma RSA generada: true
Solicitud incompleta rechazada
```
