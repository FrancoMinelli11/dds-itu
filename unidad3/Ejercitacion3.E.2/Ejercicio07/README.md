# Ejercicio 7: Generador de Componentes de Interfaz Gráfica Minimalista

## Objetivo
Implementar un Factory Method que coordine la creación de familias de objetos visuales coherentes bajo un entorno con reglas de diseño específicas.

## Consigna
- Crear componentes gráficos que respondan a eventos de interacción según el modo de pantalla activo.
- Asegurar que la factoría construya exclusivamente elementos visuales compatibles entre sí para mantener la coherencia estética.

### Restricciones técnicas
- La estructura creadora debe garantizar que los componentes generados mantengan un contrato estricto de renderizado.
- Las subclases creadoras deben especializarse en producir componentes con propiedades geométricas homogéneas.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Componente.java`
- `CreadorInterfaz.java`
- `BotonEscritorio.java`
- `EtiquetaEscritorio.java`
- `CreadorEscritorio.java`
- `BotonMovil.java`
- `EtiquetaMovil.java`
- `CreadorMovil.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        CreadorInterfaz[] modos = {new CreadorEscritorio(), new CreadorMovil()};
        for (CreadorInterfaz modo : modos) {
            Componente boton = modo.crearBoton();
            Componente segundo = modo.crearEtiqueta();
            boton.renderizar();
            segundo.renderizar();
            boton.interactuar("clic");
            segundo.interactuar("texto de ejemplo");
        }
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
Los componentes y eventos gráficos se simulan en consola.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio07__Main.png)

```text
Renderizar Boton estilo Escritorio
Renderizar Etiqueta estilo Escritorio
Boton Escritorio: clic
Etiqueta Escritorio: texto de ejemplo
Renderizar Boton estilo Movil
Renderizar Etiqueta estilo Movil
Boton Movil: clic
Etiqueta Movil: texto de ejemplo
```
