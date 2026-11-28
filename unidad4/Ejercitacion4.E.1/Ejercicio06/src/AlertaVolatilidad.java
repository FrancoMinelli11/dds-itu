public class AlertaVolatilidad implements ObservadorCotizacion {
    @Override
    public void actualizar(String nombre, double precio, double variacion) {
        if (Math.abs(variacion) >= 5) System.out.println("Alerta de volatilidad: " + nombre);
    }
}
