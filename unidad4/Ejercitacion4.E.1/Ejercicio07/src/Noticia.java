public class Noticia {
    private final String categoria;
    private final String titulo;
    public Noticia(String categoria, String titulo) {
        this.categoria = categoria;
        this.titulo = titulo;
    }
    public String getClave() { return categoria; }
    public String getTitulo() { return titulo; }
}
