public class Postal implements Envio {
    public String calcular(double peso, double distancia) {
        return "Postal: costo $" + (peso * 10 + distancia * 2) + ", plazo 5 días";
    }
}
