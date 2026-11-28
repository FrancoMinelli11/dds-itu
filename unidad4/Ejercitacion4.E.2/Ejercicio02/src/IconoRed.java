public class IconoRed implements ObservadorRed {
    @Override
    public void actualizar(String estado) {
        System.out.println("Icono: " + estado);
    }
}
