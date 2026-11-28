public class Miniatura implements ObservadorReproduccion {
    @Override
    public void actualizar(String cancion, String estado) {
        System.out.println("Miniatura: " + cancion + " - " + estado);
    }
}
