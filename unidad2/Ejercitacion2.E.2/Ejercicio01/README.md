# Ejercicio 1: Configuración General de una Biblioteca

## Objetivo
Implementar un Singleton básico que centralice la configuración y permita compartir una única instancia entre diferentes módulos.

## Consigna
- Consultar y modificar el nombre de la biblioteca, el máximo de libros por socio y el plazo de devolución.
- Acceder a la configuración desde los módulos de préstamos y consultas.
- Reflejar en ambos módulos las modificaciones realizadas.

### Restricciones técnicas
- La clase de configuración debe impedir su instanciación directa desde el código cliente.
- Debe proporcionar un método de acceso que retorne siempre la misma instancia.
- Los atributos deben ser privados y rechazar nombres vacíos o valores numéricos menores o iguales a cero.
- Se debe comprobar mediante una comparación de identidad que ambos módulos utilizan el mismo objeto.

## Estructura de las clases
- `Main.java`: crea los objetos y muestra el funcionamiento.
- `Configuracion.java`: clase utilizada por el programa.
- `Modulo.java`: clase utilizada por el programa.

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Modulo prestamos = new Modulo(), consultas = new Modulo();
        System.out.println("Prestamos: " + prestamos.configuracion);
        prestamos.configuracion.configurar("Biblioteca Municipal",5,14);
        System.out.println("Consultas: " + consultas.configuracion);
        System.out.println("Misma instancia: " + (prestamos.configuracion == consultas.configuracion));
        try {
            consultas.configuracion.configurar("",0,0);
        } catch (IllegalArgumentException e) {
            System.out.println("Configuracion invalida rechazada");
        }
    }
}
```

## Ejecutar en IntelliJ IDEA
Abrí la carpeta de este ejercicio como proyecto y ejecutá `Main`. Para abrir toda la unidad, importá los archivos `.iml` de los ejercicios como módulos independientes.

## Ejecutar en consola
Desde la carpeta del ejercicio, con JDK 17:
```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad2__Ejercitacion2.E.2__Ejercicio01__Main.png)

```text
Prestamos: Biblioteca Central, maximo 3, plazo 7 dias
Consultas: Biblioteca Municipal, maximo 5, plazo 14 dias
Misma instancia: true
Configuracion invalida rechazada
```

Las fechas y el orden de operaciones concurrentes pueden variar.
