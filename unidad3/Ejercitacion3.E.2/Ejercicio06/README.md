# Ejercicio 6: Factoría de Métodos de Envío Logístico

## Objetivo
Manejar la propagación y creación dinámica de servicios de cálculo logístico mediante un punto centralizado y polimórfico.

## Consigna
- Calcular tarifas de envío aplicando las reglas de peso, distancia y recargo particulares de cada transportista seleccionado.
- Permitir que el sistema elija y construya el servicio de transporte adecuado basándose en los datos geográficos de la orden.

### Restricciones técnicas
- Los servicios de transporte concretos deben implementar una interfaz común que devuelva el costo total y el tiempo estimado.
- La factoría encargada de instanciar el método de envío debe validar que los datos de destino cumplan con los requisitos del transportista seleccionado.

## Estructura de las clases
- `Main.java`: demuestra el funcionamiento.
- `Envio.java`
- `Postal.java`
- `Expreso.java`
- `Retiro.java`
- `CreadorEnvio.java`
- `CreadorPostal.java`
- `CreadorExpreso.java`
- `CreadorRetiro.java`
- `Selector.java`

## Código Main.java
```java
public class Main {
    public static void main(String[] args) {
        for (String tipo : new String[]{"postal", "expreso", "retiro"}) {
            Envio envio = Selector.seleccionar(tipo).crear("Mendoza", 2, 20);
            System.out.println(envio.calcular(2, 20));
        }
        try { Selector.seleccionar("postal").crear("", 2, 20); }
        catch (IllegalArgumentException e) { System.out.println("Destino inválido rechazado"); }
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
Las tarifas y los plazos son valores de ejemplo.

## Salida de ejemplo

![Ejecución en consola](../../../capturas_java/unidad3__Ejercitacion3.E.2__Ejercicio06__Main.png)

```text
Postal: costo $60.0, plazo 5 d�as
Expreso: costo $90.0, plazo 2 d�as
Retiro: costo $0, plazo 0 d�as
Destino inv�lido rechazado
```
