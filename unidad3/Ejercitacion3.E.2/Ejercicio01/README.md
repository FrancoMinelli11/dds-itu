# Ejercicio 1: Generador Básico de Perfiles de Usuario

## Objetivo
Comprender la estructura básica y el propósito fundamental del patrón Factory Method delegando la instanciación de objetos en subclases especializadas.

## Consigna
- Definir una interfaz común para los perfiles que permita consultar el rol y los permisos básicos asignados.
- Permitir la creación de perfiles de estudiante y perfiles de docente mediante clases creadoras concretas.

### Restricciones técnicas
- El código cliente no debe utilizar operadores de instanciación directa para crear los perfiles, sino que debe invocar un método de fábrica abstracto o virtual.
- Las clases creadoras concretas deben retornar el tipo de perfil correspondiente a su especialidad.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Perfil.java`
- `CreadorPerfil.java`
- `Estudiante.java`
- `CreadorEstudiante.java`
- `Docente.java`
- `CreadorDocente.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        CreadorPerfil creadorEstudiante = new CreadorEstudiante();
        CreadorPerfil creadorDocente = new CreadorDocente();
        System.out.println(creadorEstudiante.crear().descripcion());
        System.out.println(creadorDocente.crear().descripcion());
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

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio01__Main.png)

```text
Estudiante: consultar materias e inscribirse
Docente: consultar cursos y cargar notas
```
