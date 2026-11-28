public class BarraEstado implements ObservadorRed {
    @Override
    public void actualizar(String estado) {
        System.out.println("Estado de red: " + estado);
    }
}
