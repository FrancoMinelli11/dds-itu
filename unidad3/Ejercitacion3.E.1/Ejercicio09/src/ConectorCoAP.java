public class ConectorCoAP implements Conector {
    private final String direccion;
    private boolean conectado;
    public ConectorCoAP(String direccion) { this.direccion = direccion; }
    public void iniciar() { conectado = true; System.out.println("CoAP iniciado en " + direccion); }
    public void leer() {
        if (!conectado) throw new IllegalStateException("Conector cerrado");
        System.out.println("CoAP: lectura simulada");
    }
    public void close() { conectado = false; System.out.println("CoAP cerrado"); }
}
