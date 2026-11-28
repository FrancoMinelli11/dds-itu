public class Main {
    public static void main(String[] args) {
        CreadorReporte uno = new CreadorReportePDF();
        CreadorReporte dos = new CreadorReporteCSV();
        uno.emitir("Ventas mensuales", 1000);
        dos.emitir("Ventas mensuales", 1000);
        try { uno.emitir("Dato inválido", -1); }
        catch (IllegalArgumentException e) { System.out.println("Datos inválidos rechazados"); }
    }
}
