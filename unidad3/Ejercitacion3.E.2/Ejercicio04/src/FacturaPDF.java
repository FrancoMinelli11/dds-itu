public class FacturaPDF implements Factura {
    public void generar(String descripcion, double monto) {
        if (descripcion == null || descripcion.isBlank() || !Double.isFinite(monto) || monto < 0) {
            throw new IllegalArgumentException("Datos monetarios inválidos");
        }
        System.out.println("PDF simulado | Concepto: " + descripcion + " | Subtotal: " + monto);
        System.out.println("Impuesto de ejemplo (21%): " + monto * 0.21 + " | Total: " + monto * 1.21);
    }
}
