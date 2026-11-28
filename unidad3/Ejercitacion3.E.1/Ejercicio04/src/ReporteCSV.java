import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReporteCSV implements Reporte {
    public void generar(String descripcion, double monto) {
        if (descripcion == null || descripcion.isBlank() || !Double.isFinite(monto) || monto < 0) {
            throw new IllegalArgumentException("Datos monetarios inválidos");
        }
        String valor = "\"" + descripcion.replace("\"", "\"\"") + "\"";
        String contenido = "concepto,subtotal\n" + valor + "," + monto + "\n";
        try {
            Files.writeString(Path.of("reporte.csv"), contenido);
            System.out.println("CSV generado: reporte.csv");
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo escribir el CSV", e);
        }
    }
}
