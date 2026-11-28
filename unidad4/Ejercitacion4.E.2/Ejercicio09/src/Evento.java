public final class Evento {
    private final String severidad;
    private final String datos;

    public Evento(String severidad, String datos) {
        if (severidad == null || severidad.isBlank() || datos == null) throw new IllegalArgumentException("Evento inválido");
        this.severidad = severidad;
        this.datos = datos;
    }
    public String getTipo() { return severidad; }
    public String getDatos() { return datos; }
}
