public class ConectorModBus implements Conector {
    private final String direccion;
    private boolean conectado;
    public ConectorModBus(String direccion) { this.direccion = direccion; }
    public void iniciar() { conectado = true; System.out.println("ModBus iniciado en " + direccion); }
    public void leer() {
        if (!conectado) throw new IllegalStateException("Conector cerrado");
        System.out.println("ModBus: lectura simulada");
    }
    public void close() { conectado = false; System.out.println("ModBus cerrado"); }
}
