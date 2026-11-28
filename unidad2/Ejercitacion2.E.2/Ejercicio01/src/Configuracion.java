final class Configuracion {
    private static final Configuracion INSTANCIA = new Configuracion();
    private String nombre = "Biblioteca Central";
    private int maximo = 3, plazo = 7;
    private Configuracion() {
    }
    static Configuracion obtenerInstancia() {
        return INSTANCIA;
    }
    void configurar(String nombre, int maximo, int plazo) {
        if (nombre == null || nombre.isBlank() || maximo <= 0 || plazo <= 0) throw new IllegalArgumentException("Configuracion invalida");
        this.nombre=nombre;
        this.maximo=maximo;
        this.plazo=plazo;
    }
    String nombre() {
        return nombre;
    }
    int maximo() {
        return maximo;
    }
    int plazo() {
        return plazo;
    }
    public String toString() {
        return nombre + ", maximo " + maximo + ", plazo " + plazo + " dias";
    }
}
