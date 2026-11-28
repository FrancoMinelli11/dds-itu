public class Monedero implements Pago {
    public String cobrar(double monto) {
        if (!Double.isFinite(monto) || monto < 1) throw new IllegalArgumentException("Monto mínimo: 1");
        double total = monto * 1.02;
        return "Monedero: comprobante simulado, total $" + total;
    }
}
