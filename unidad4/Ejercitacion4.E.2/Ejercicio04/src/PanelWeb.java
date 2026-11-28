public class PanelWeb implements ObservadorPrecio {
    @Override
    public void actualizar(String nombre, double precio, double descuento) {
        System.out.println("Panel: " + nombre + " bajó " + descuento + "%");
    }
}
