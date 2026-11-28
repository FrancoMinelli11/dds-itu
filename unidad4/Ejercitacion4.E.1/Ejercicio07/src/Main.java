public class Main {
    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma();
        Usuario ana = new Usuario("Ana");
        Usuario luis = new Usuario("Luis");
        plataforma.suscribir("Tecnología", ana);
        plataforma.suscribir("Deportes", luis);
        plataforma.publicar(new Noticia("Tecnología", "Nueva publicación"));
        plataforma.cancelar("Tecnología", ana);
        plataforma.publicar(new Noticia("Tecnología", "Sin suscriptores"));
        plataforma.publicar(new Noticia("Deportes", "Otro tema"));
    }
}
