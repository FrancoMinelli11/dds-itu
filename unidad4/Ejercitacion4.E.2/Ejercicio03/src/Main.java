public class Main {
    public static void main(String[] args) throws Exception {
        Juego juego = new Juego();
        PantallaJuego pantalla = new PantallaJuego();
        HistorialRecords records = new HistorialRecords();
        juego.suscribir(pantalla);
        juego.suscribir(records);
        juego.sumarPuntos(100);
        juego.sumarPuntos(50);
        juego.desuscribir(pantalla);
        juego.sumarPuntos(25);
    }
}
