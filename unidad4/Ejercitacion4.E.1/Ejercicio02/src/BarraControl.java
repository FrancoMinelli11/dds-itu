public class BarraControl implements ObservadorReproduccion {
    @Override
    public void actualizar(String cancion, String estado) {
        System.out.println("Barra: " + cancion + " - " + estado);
    }
}
