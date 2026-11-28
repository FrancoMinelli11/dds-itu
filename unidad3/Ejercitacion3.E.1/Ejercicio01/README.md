# Ejercicio 1: Generador Básico de Documentos de Texto

## Objetivo
Comprender la estructura básica y el propósito fundamental del patrón Factory Method delegando la instanciación de objetos en subclases especializadas.

## Consigna
- Definir una interfaz común para los documentos que permita invocar una operación de apertura o renderizado básico.
- Permitir la creación de documentos de texto plano y documentos enriquecidos mediante clases creadoras concretas.

### Restricciones técnicas
- El código cliente no debe utilizar operadores de instanciación directa para crear los documentos, sino que debe invocar un método de fábrica abstracto o virtual.
- Las clases creadoras concretas deben retornar el tipo de documento correspondiente a su especialidad.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Documento.java`
- `CreadorDocumento.java`
- `TextoPlano.java`
- `CreadorTextoPlano.java`
- `TextoEnriquecido.java`
- `CreadorTextoEnriquecido.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        CreadorDocumento texto = new CreadorTextoPlano();
        CreadorDocumento enriquecido = new CreadorTextoEnriquecido();
        texto.crear().abrir();
        enriquecido.crear().abrir();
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

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio01__Main.png)

```text
Abriendo documento de texto plano
Abriendo documento de texto enriquecido
```
