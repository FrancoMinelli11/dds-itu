public class PantallaJuego implements ObservadorPuntaje {
    @Override
    public void actualizar(int puntos) {
        System.out.println("Puntuación en pantalla: " + puntos);
    }
}
