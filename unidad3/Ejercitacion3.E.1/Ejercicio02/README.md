# Ejercicio 2: Creador de Conexiones a Motores de Base de Datos

## Objetivo
Aplicar el patrón Factory Method para encapsular la lógica de selección y construcción de objetos con interfaces similares pero comportamientos subyacentes distintos.

## Consigna
- Proveer una interfaz de conexión genérica que declare métodos para ejecutar consultas de prueba.
- Implementar creadores específicos para cada motor de base de datos que devuelvan su respectivo conector configurado.

### Restricciones técnicas
- La lógica que decide qué creador instanciar debe estar separada de la lógica de negocio que utiliza la conexión.
- Cada creador concreto debe sobrescribir el método de fábrica de la clase base para retornar la conexión adecuada.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Conexion.java`
- `CreadorConexion.java`
- `ConexionSQLite.java`
- `CreadorConexionSQLite.java`
- `ConexionPostgreSQL.java`
- `CreadorConexionPostgreSQL.java`
- `SelectorConexion.java`
- `ServicioDatos.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        String motor = "PostgreSQL";
        CreadorConexion creador = SelectorConexion.seleccionar(motor);
        ServicioDatos servicio = new ServicioDatos(creador);
        servicio.mostrarDatos();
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
Las conexiones son simuladas; no requieren un servidor ni controladores JDBC.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio02__Main.png)

```text
PostgreSQL consulta: SELECT * FROM usuarios
```
