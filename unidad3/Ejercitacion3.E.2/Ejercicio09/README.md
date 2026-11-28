# Ejercicio 9: Fábrica Avanzada de Sensores Ambientales para IoT

## Objetivo
Diseñar un reto avanzado que combine el Factory Method con principios SOLID, gestión de estado de conexiones y manejo eficiente de recursos bajo alta concurrencia.

## Consigna
- Inicializar y configurar canales de lectura de sensores específicos validando parámetros de hardware y direcciones de memoria.
- Proveer un mecanismo centralizado que cree el conector adecuado y registre métricas de estado operativo inicial para cada protocolo.

### Restricciones técnicas
- Las factorías concretas deben implementar manejo de excepciones robusto ante fallos en la inicialización de los puertos de hardware.
- La arquitectura debe permitir registrar nuevas factorías de protocolos en tiempo de ejecución sin modificar el código base de la aplicación.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Conector.java`
- `CreadorConector.java`
- `Registro.java`
- `ConectorModBus.java`
- `CreadorModBus.java`
- `ConectorI2C.java`
- `CreadorI2C.java`
- `ConectorSPI.java`
- `CreadorSPI.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Registro registro = new Registro();
        registro.registrar("ModBus", new CreadorModBus());
        registro.registrar("I2C", new CreadorI2C());
        registro.registrar("SPI", new CreadorSPI());
        for (String protocolo : new String[]{"ModBus", "I2C", "SPI"}) {
            try (Conector conector = registro.crear(protocolo, "12", "clave-ejemplo")) {
                conector.leer();
            }
            System.out.println("Iniciados: " + registro.cantidad(protocolo));
        }
        try { registro.crear("ModBus", "", ""); }
        catch (IllegalArgumentException e) { System.out.println("Configuración inválida rechazada"); }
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
Los puertos y protocolos de hardware son simulados; la dirección se representa con un número decimal.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio09__Main.png)

```text
ModBus iniciado en 12
ModBus: lectura simulada
ModBus cerrado
Iniciados: 1
I2C iniciado en 12
I2C: lectura simulada
I2C cerrado
Iniciados: 1
SPI iniciado en 12
SPI: lectura simulada
SPI cerrado
Iniciados: 1
Configuraci�n inv�lida rechazada
```
