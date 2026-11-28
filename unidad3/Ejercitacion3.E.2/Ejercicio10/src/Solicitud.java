public class Solicitud {
    private final String propietario;
    private final String identificacion;
    private final String inmueble;
    public Solicitud(String propietario, String identificacion, String inmueble) {
        this.propietario = propietario;
        this.identificacion = identificacion;
        this.inmueble = inmueble;
    }
    public String getPropietario() { return propietario; }
    public String getIdentificacion() { return identificacion; }
    public String getInmueble() { return inmueble; }
    public void validar() {
        if (propietario == null || propietario.isBlank() || identificacion == null || !identificacion.matches("[A-Za-z0-9-]{3,30}") || inmueble == null || inmueble.isBlank()) {
            throw new IllegalArgumentException("Faltan datos o son inválidos");
        }
    }
}
