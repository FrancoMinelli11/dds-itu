public abstract class CreadorFactura {
    protected abstract Factura crear();
    public void emitir(String descripcion, double monto) {
        if (descripcion == null || descripcion.isBlank() || !Double.isFinite(monto) || monto < 0) throw new IllegalArgumentException("Datos inválidos");
        crear().generar(descripcion, monto);
    }
}
