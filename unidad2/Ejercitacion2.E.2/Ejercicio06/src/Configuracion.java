import java.time.LocalTime;

final class Configuracion {
    private String nombre = "Hospital Central";
    private LocalTime apertura = LocalTime.of(8,0), cierre = LocalTime.of(18,0);
    private int duracion = 30;
    private Configuracion() {
        System.out.println("Configuracion creada");
    }
    private static class Contenedor {
        static final Configuracion INSTANCIA = new Configuracion();
    }
    static Configuracion obtenerInstancia() {
        return Contenedor.INSTANCIA;
    }
    void configurar(String nombre, LocalTime apertura, LocalTime cierre, int duracion) {
        if (nombre==null || nombre.isBlank() || apertura==null || cierre==null || !cierre.isAfter(apertura) || duracion<=0) throw new IllegalArgumentException("Configuracion invalida");
        this.nombre=nombre;
        this.apertura=apertura;
        this.cierre=cierre;
        this.duracion=duracion;
    }
    String nombre() {
        return nombre;
    }
    LocalTime apertura() {
        return apertura;
    }
    LocalTime cierre() {
        return cierre;
    }
    int duracion() {
        return duracion;
    }
    public String toString() {
        return nombre + " " + apertura + "-" + cierre + ", turnos " + duracion + " min";
    }
}
