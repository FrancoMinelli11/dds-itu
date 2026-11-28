public class ConectorI2C implements Conector {
    private final String direccion;
    private boolean conectado;
    public ConectorI2C(String direccion) { this.direccion = direccion; }
    public void iniciar() { conectado = true; System.out.println("I2C iniciado en " + direccion); }
    public void leer() {
        if (!conectado) throw new IllegalStateException("Conector cerrado");
        System.out.println("I2C: lectura simulada");
    }
    public void close() { conectado = false; System.out.println("I2C cerrado"); }
}
