# Ejercicio 7: Sistema de Suscripción a Canales de Noticias Digitales

## Objetivo
Implementar un Observer que gestione suscripciones filtradas y selectivas bajo un entorno de múltiples tópicos de interés.

## Consigna
- Permitir que los usuarios se suscriban o cancelen su suscripción a categorías de noticias particulares.
- Publicar un nuevo artículo especificando su categoría y asegurar que solo los usuarios registrados en ese tópico reciban el aviso.

### Restricciones técnicas
- El sistema central de publicaciones debe actuar como un intermediario o gestor de eventos filtrados por clave temática.
- Los clientes observadores deben implementar una interfaz unificada que reciba el objeto de la noticia publicada.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Noticia.java`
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
        plataforma.suscribir("Tecnología", ana);
        plataforma.suscribir("Deportes", luis);
        plataforma.publicar(new Noticia("Tecnología", "Nueva publicación"));
        plataforma.cancelar("Tecnología", ana);
        plataforma.publicar(new Noticia("Tecnología", "Sin suscriptores"));
        plataforma.publicar(new Noticia("Deportes", "Otro tema"));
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

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.1__Ejercicio07__Main.png)

```text
Ana recibe Tecnología: Nueva publicación
Luis recibe Deportes: Otro tema
```
