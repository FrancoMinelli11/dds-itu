public class AlarmaLimite implements ObservadorCotizacion {
    @Override
    public void actualizar(String nombre, double precio, double variacion) {
        if (Math.abs(variacion) >= 5) System.out.println("Alarma de límite: " + nombre);
    }
}
