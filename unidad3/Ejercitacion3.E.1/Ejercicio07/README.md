# Ejercicio 7: Generador de Elementos de Interfaz Gráfica Adaptativa

## Objetivo
Implementar un Factory Method que coordine la creación de familias de objetos visuales coherentes bajo un entorno con reglas de diseño específicas.

## Consigna
- Crear componentes gráficos interactivos que respondan a eventos de pulsación o escritura según el tema visual activo.
- Asegurar que la factoría construya exclusivamente elementos visuales compatibles entre sí para evitar mezclas de estilos en pantalla.

### Restricciones técnicas
- La estructura creadora debe garantizar que los componentes generados mantengan un contrato estricto de renderizado gráfico.
- Las subclases creadoras deben especializarse en producir componentes con propiedades estéticas homogéneas.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Componente.java`
- `CreadorInterfaz.java`
- `BotonOscuro.java`
- `CampoTextoOscuro.java`
- `CreadorOscuro.java`
- `BotonMovil.java`
- `CampoTextoMovil.java`
- `CreadorMovil.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        CreadorInterfaz[] modos = {new CreadorOscuro(), new CreadorMovil()};
        for (CreadorInterfaz modo : modos) {
            Componente boton = modo.crearBoton();
            Componente segundo = modo.crearCampoTexto();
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

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio07__Main.png)

```text
Renderizar Boton estilo Oscuro
Renderizar CampoTexto estilo Oscuro
Boton Oscuro: clic
CampoTexto Oscuro: texto de ejemplo
Renderizar Boton estilo Movil
Renderizar CampoTexto estilo Movil
Boton Movil: clic
CampoTexto Movil: texto de ejemplo
```
