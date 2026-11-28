public class Widget implements ObservadorReproduccion {
    @Override
    public void actualizar(String cancion, String estado) {
        System.out.println("Widget: " + cancion + " - " + estado);
    }
}
