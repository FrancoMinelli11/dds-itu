public final class Titulo {
    private final String contenido;
    private final String codigo;
    private final String firma;
    public Titulo(String contenido, String codigo, String firma) {
        this.contenido = contenido;
        this.codigo = codigo;
        this.firma = firma;
    }
    public String getContenido() { return contenido; }
    public String getCodigo() { return codigo; }
    public String getFirma() { return firma; }
}
