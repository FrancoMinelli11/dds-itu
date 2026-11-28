public class ReportePDF implements Reporte {
    public void generar(String descripcion, double monto) {
        if (descripcion == null || descripcion.isBlank() || !Double.isFinite(monto) || monto < 0) {
            throw new IllegalArgumentException("Datos monetarios inválidos");
        }
        System.out.println("PDF simulado | Concepto: " + descripcion + " | Subtotal: " + monto);

    }
}
