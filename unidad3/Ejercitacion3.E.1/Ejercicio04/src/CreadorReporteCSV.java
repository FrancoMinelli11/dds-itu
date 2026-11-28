public class CreadorReporteCSV extends CreadorReporte {
    protected Reporte crear() { return new ReporteCSV(); }
}
