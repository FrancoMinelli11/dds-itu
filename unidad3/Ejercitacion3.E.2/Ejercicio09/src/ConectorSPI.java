public class ConectorSPI implements Conector {
    private final String direccion;
    private boolean conectado;
    public ConectorSPI(String direccion) { this.direccion = direccion; }
    public void iniciar() { conectado = true; System.out.println("SPI iniciado en " + direccion); }
    public void leer() {
        if (!conectado) throw new IllegalStateException("Conector cerrado");
        System.out.println("SPI: lectura simulada");
    }
    public void close() { conectado = false; System.out.println("SPI cerrado"); }
}
