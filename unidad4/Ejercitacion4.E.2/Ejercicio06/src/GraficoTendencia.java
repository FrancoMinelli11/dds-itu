public class GraficoTendencia implements ObservadorCotizacion {
    @Override
    public void actualizar(String nombre, double precio, double variacion) {
        System.out.println("Gráfico: " + nombre + " = " + precio + ", variación " + variacion + "%");
    }
}
