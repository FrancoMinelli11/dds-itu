public final class Evento {
    private final String tipo;
    private final String datos;

    public Evento(String tipo, String datos) {
        if (tipo == null || tipo.isBlank() || datos == null) throw new IllegalArgumentException("Evento inválido");
        this.tipo = tipo;
        this.datos = datos;
    }
    public String getTipo() { return tipo; }
    public String getDatos() { return datos; }
}
