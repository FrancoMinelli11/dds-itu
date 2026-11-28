public class Expreso implements Envio {
    public String calcular(double peso, double distancia) {
        return "Expreso: costo $" + ((peso * 10 + distancia * 2) * 1.5) + ", plazo 2 días";
    }
}
