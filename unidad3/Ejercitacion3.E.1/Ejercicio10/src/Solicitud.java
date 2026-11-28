public class Solicitud {
    private final String contribuyente;
    private final String identificacionFiscal;
    private final double importe;
    public Solicitud(String contribuyente, String identificacionFiscal, double importe) {
        this.contribuyente = contribuyente;
        this.identificacionFiscal = identificacionFiscal;
        this.importe = importe;
    }
    public String getContribuyente() { return contribuyente; }
    public String getIdentificacionFiscal() { return identificacionFiscal; }
    public double getImporte() { return importe; }
    public void validar() {
        if (contribuyente == null || contribuyente.isBlank() || identificacionFiscal == null || !identificacionFiscal.matches("[A-Za-z0-9-]{3,30}") || !Double.isFinite(importe) || importe <= 0) {
            throw new IllegalArgumentException("Faltan datos o son inválidos");
        }
    }
}
