public class CreadorReportePDF extends CreadorReporte {
    protected Reporte crear() { return new ReportePDF(); }
}
