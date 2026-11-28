# Ejercicio 10: Sistema Empresarial de Emisión de Títulos de Propiedad

## Objetivo
Desarrollar un Factory Method robusto de grado empresarial que combine seguridad estricta, validación de reglas legales complejas y protección contra errores de instanciación.

## Consigna
- Construir títulos de propiedad electrónicos que incluyan códigos de validación notarial y firmas digitales generadas según las leyes de la jurisdicción emisora.
- Validar la integridad de los datos legales antes de permitir que la factoría devuelva el documento oficial listo para su registro.

### Restricciones técnicas
- La implementación de las factorías y sus productos debe ser completamente segura ante entornos multihilo y resistente a intentos de inyección de parámetros inválidos.
- La estructura debe impedir la creación de documentos legales si los datos obligatorios de la jurisdicción no están presentes en el contexto de la solicitud.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Solicitud.java`
- `Titulo.java`
- `FirmaDigital.java`
- `CreadorTitulo.java`
- `CreadorNorte.java`
- `CreadorSur.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Solicitud solicitud = new Solicitud("Ana Ejemplo", "ABC-123", "Parcela 101");
        CreadorTitulo creador = new CreadorNorte();
        Titulo documento = creador.crear(solicitud);
        System.out.println(documento.getContenido());
        System.out.println("Código de ejemplo: " + documento.getCodigo());
        System.out.println("Firma RSA generada: " + !documento.getFirma().isEmpty());
        try { creador.crear(new Solicitud("", "", "Parcela 101")); }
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
Ejemplo didáctico: usa jurisdicciones ficticias y una clave temporal. El código y la firma no tienen validez notarial, la clave pública no se conserva y el título no está listo para registrarse.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio10__Main.png)

```text
<documento jurisdiccion="Norte"><titular>Ana Ejemplo</titular><identificacion>ABC-123</identificacion><dato>Parcela 101</dato><codigo>e8ea0520-6886-4147-9d82-a7f83de906bf</codigo></documento>
C�digo de ejemplo: e8ea0520-6886-4147-9d82-a7f83de906bf
Firma RSA generada: true
Solicitud incompleta rechazada
```
