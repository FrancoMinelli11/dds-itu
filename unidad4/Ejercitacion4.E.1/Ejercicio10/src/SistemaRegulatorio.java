public class SistemaRegulatorio implements ObservadorRiesgo {
    private final String nombre;
    private final boolean falla;
    public SistemaRegulatorio(String nombre, boolean falla) {
        this.nombre = nombre;
        this.falla = falla;
    }
    public String getNombre() { return nombre; }
    public void procesar(String cliente, String nivel) {
        if (falla) throw new IllegalStateException("Error simulado");
        System.out.println(nombre + " procesó " + cliente + ": " + nivel);
    }
}
