# Ejercicio 1: Notificador de Clic en Botón de Interfaz

## Objetivo
Comprender la estructura básica y el propósito fundamental del patrón Observer mediante la relación de uno a muchos entre un sujeto observable y sus observadores dependientes.

## Consigna
- Permitir registrar funciones o manejadores de eventos interesados en las acciones de pulsación del botón.
- Notificar de forma automática a todos los oyentes suscritos cada vez que se simule un evento de clic sobre el componente gráfico.

### Restricciones técnicas
- El sujeto observable (Botón) debe mantener una colección interna genérica de observadores sin acoplarse a implementaciones concretas de ventanas.
- Los observadores deben implementar una interfaz o contrato común que declare el método de recepción del evento de clic.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `OyenteClic.java`
- `Boton.java`
- `Ventana.java`
- `RegistroClic.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) throws Exception {
        Boton boton = new Boton("Guardar");
        boton.suscribir(new Ventana());
        boton.suscribir(new RegistroClic());
        boton.hacerClic();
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

![Ejecución en consola](../../../capturas_java/unidad4__Ejercitacion4.E.2__Ejercicio01__Main.png)

```text
Ventana: se pulsó Guardar
Registro: clic en Guardar
```
