# Ejercicio 3: Sistema de Notificaciones Multiplataforma Básico

## Objetivo
Utilizar el patrón Factory Method para estandarizar la creación de objetos que comparten un contrato común de comportamiento.

## Consigna
- Definir un contrato de notificación que reciba un mensaje de texto y ejecute su envío simulado.
- Crear factorías concretas encargadas de producir notificadores por correo y por SMS de forma independiente.

### Restricciones técnicas
- Las clases consumidoras de las notificaciones deben interactuar exclusivamente con la interfaz abstracta del canal de envío.
- La creación de los objetos de notificación debe resolverse exclusivamente a través de los métodos de fábrica correspondientes.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Notificacion.java`
- `CreadorNotificacion.java`
- `Correo.java`
- `CreadorCorreo.java`
- `SMS.java`
- `CreadorSMS.java`
- `ServicioAlertas.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        ServicioAlertas correo = new ServicioAlertas(new CreadorCorreo());
        ServicioAlertas sms = new ServicioAlertas(new CreadorSMS());
        correo.avisar("Bienvenido");
        sms.avisar("Código de acceso");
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
Los envíos se muestran en consola.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.1__Ejercicio03__Main.png)

```text
Correo: Bienvenido
SMS: C�digo de acceso
```
