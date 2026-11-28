public class TablaConversion implements ObservadorCotizacion {
    @Override
    public void actualizar(String nombre, double precio, double variacion) {
        System.out.println("Tabla: " + nombre + " = " + precio);
    }
}
