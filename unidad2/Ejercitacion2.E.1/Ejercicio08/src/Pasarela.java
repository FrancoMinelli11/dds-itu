final class Pasarela implements ServicioPago {
    private static final Pasarela INSTANCIA = new Pasarela();
    private Pasarela() {
    }
    public static Pasarela obtenerInstancia() {
        return INSTANCIA;
    }
    public boolean pagar(double importe) {
        if (importe <= 0) throw new IllegalArgumentException("Importe invalido");
        System.out.println("Pago simulado: " + importe);
        return true;
    }
}
