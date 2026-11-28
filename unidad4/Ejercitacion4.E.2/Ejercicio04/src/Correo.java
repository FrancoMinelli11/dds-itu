public class Correo implements ObservadorPrecio {
    @Override
    public void actualizar(String nombre, double precio, double descuento) {
        System.out.println("Correo simulado: " + nombre + " cuesta " + precio + ", rebaja " + descuento + "%");
    }
}
