public class ConectorHTTP implements Conector {
    private final String direccion;
    private boolean conectado;
    public ConectorHTTP(String direccion) { this.direccion = direccion; }
    public void iniciar() { conectado = true; System.out.println("HTTP iniciado en " + direccion); }
    public void leer() {
        if (!conectado) throw new IllegalStateException("Conector cerrado");
        System.out.println("HTTP: lectura simulada");
    }
    public void close() { conectado = false; System.out.println("HTTP cerrado"); }
}
