public class Main {
    public static void main(String[] args) throws Exception {
        Reproductor reproductor = new Reproductor();
        reproductor.suscribir(new BarraControl());
        reproductor.suscribir(new Miniatura());
        reproductor.suscribir(new Widget());
        reproductor.cambiar("Canción de ejemplo", "reproduciendo");
        reproductor.cambiar("Canción de ejemplo", "pausado");
    }
}
