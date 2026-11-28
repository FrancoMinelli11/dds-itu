public class Video {
    private final String canal;
    private final String titulo;
    public Video(String canal, String titulo) {
        this.canal = canal;
        this.titulo = titulo;
    }
    public String getClave() { return canal; }
    public String getTitulo() { return titulo; }
}
