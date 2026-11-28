# Ejercicio 9: Fábrica Avanzada de Conectores IoT para Telemetría

## Objetivo
Diseñar un reto avanzado que combine el Factory Method con principios SOLID, gestión de estado de conexiones y manejo eficiente de recursos bajo alta concurrencia.

## Consigna
- Inicializar y configurar canales de comunicación IoT específicos validando parámetros de seguridad y credenciales de red.
- Proveer un mecanismo centralizado que cree el conector adecuado y registre métricas de estado operativo inicial para cada protocolo.

### Restricciones técnicas
- Las factorías concretas deben implementar manejo de excepciones robusto ante fallos en la inicialización de los protocolos de red.
- La arquitectura debe permitir registrar nuevas factorías de protocolos en tiempo de ejecución sin modificar el código base de la aplicación.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Conector.java`
- `CreadorConector.java`
- `Registro.java`
- `ConectorMQTT.java`
- `CreadorMQTT.java`
- `ConectorHTTP.java`
- `CreadorHTTP.java`
- `ConectorCoAP.java`
- `CreadorCoAP.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        Registro registro = new Registro();
        registro.registrar("MQTT", new CreadorMQTT());
        registro.registrar("HTTP", new CreadorHTTP());
        registro.registrar("CoAP", new CreadorCoAP());
        for (String protocolo : new String[]{"MQTT", "HTTP", "CoAP"}) {
            try (Conector conector = registro.crear(protocolo, "servidor-ejemplo", "clave-ejemplo")) {
                conector.leer();
            }
            System.out.println("Iniciados: " + registro.cantidad(protocolo));
        }
        try { registro.crear("MQTT", "", ""); }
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
Los protocolos y credenciales son simulados; no establece conexiones de red reales.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio09__Main.png)

```text
MQTT iniciado en servidor-ejemplo
MQTT: lectura simulada
MQTT cerrado
Iniciados: 1
HTTP iniciado en servidor-ejemplo
HTTP: lectura simulada
HTTP cerrado
Iniciados: 1
CoAP iniciado en servidor-ejemplo
CoAP: lectura simulada
CoAP cerrado
Iniciados: 1
Configuraci�n inv�lida rechazada
```
