# Ejercicio 7: Sistema de Suscripción a Canales de Video Streaming

## Objetivo
Implementar un Observer que gestione suscripciones filtradas y selectivas bajo un entorno de múltiples canales independientes.

## Consigna
- Permitir que los usuarios se suscriban o cancelen su suscripción a canales de video particulares.
- Publicar un nuevo contenido especificando el identificador del canal y asegurar que solo los usuarios registrados en dicho canal reciban la alerta.

### Restricciones técnicas
- El sistema de canales debe actuar como un gestor de eventos indexados por identificador de emisor.
- Los clientes observadores deben implementar una interfaz unificada que reciba los metadatos del video publicado.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Video.java`
- `Observador.java`
- `Usuario.java`
- `Plataforma.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma();
        Usuario ana = new Usuario("Ana");
        Usuario luis = new Usuario("Luis");
        plataforma.suscribir("Canal A", ana);
        plataforma.suscribir("Canal B", luis);
        plataforma.publicar(new Video("Canal A", "Nueva publicación"));
        plataforma.cancelar("Canal A", ana);
        plataforma.publicar(new Video("Canal A", "Sin suscriptores"));
        plataforma.publicar(new Video("Canal B", "Otro tema"));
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

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio07__Main.png)

```text
Ana recibe Canal A: Nueva publicación
Luis recibe Canal B: Otro tema
```
