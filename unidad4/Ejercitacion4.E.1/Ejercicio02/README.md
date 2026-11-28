# Ejercicio 2: Sincronizador de Interfaz para Reproductor Multimedia

## Objetivo
Aplicar el patrón Observer para desacoplar el estado central de un componente multimedia de sus múltiples representaciones visuales en pantalla.

## Consigna
- Permitir cambiar el estado de reproducción (reproduciendo, pausado, detenido) y el título de la canción actual.
- Actualizar de manera automática y simultánea a todos los componentes de la interfaz suscritos cuando el estado del reproductor cambie.

### Restricciones técnicas
- Las vistas visuales no deben realizar consultas periódicas (polling) al reproductor, sino reaccionar pasivamente a las notificaciones emitidas.
- El motor de reproducción debe encapsular la lógica de gestión de la lista de observadores de forma segura.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `ObservadorReproduccion.java`
- `Reproductor.java`
- `BarraControl.java`
- `Miniatura.java`
- `Widget.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Reproductor reproductor = new Reproductor();
        reproductor.suscribir(new BarraControl());
        reproductor.suscribir(new Miniatura());
        reproductor.suscribir(new Widget());
        reproductor.cambiar("Canción de ejemplo", "reproduciendo");
        reproductor.cambiar("Canción de ejemplo", "pausado");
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

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio02__Main.png)

```text
Barra: Canción de ejemplo - reproduciendo
Miniatura: Canción de ejemplo - reproduciendo
Widget: Canción de ejemplo - reproduciendo
Barra: Canción de ejemplo - pausado
Miniatura: Canción de ejemplo - pausado
Widget: Canción de ejemplo - pausado
```
