public class Main {
    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma();
        Usuario ana = new Usuario("Ana");
        Usuario luis = new Usuario("Luis");
        plataforma.suscribir("Canal A", ana);
        plataforma.suscribir("Canal B", luis);
        plataforma.publicar(new Video("Canal A", "Nueva publicación"));
        plataforma.cancelar("Canal A", ana);
        plataforma.publicar(new Video("Canal A", "Sin suscriptores"));
        plataforma.publicar(new Video("Canal B", "Otro tema"));
    }
}
