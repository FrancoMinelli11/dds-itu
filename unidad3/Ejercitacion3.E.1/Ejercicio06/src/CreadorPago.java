public abstract class CreadorPago {
    protected abstract Pago crearPago();
    public Pago crear(double monto) {
        if (!Double.isFinite(monto) || monto < 1) throw new IllegalArgumentException("Monto mínimo: 1");
        return crearPago();
    }
}
