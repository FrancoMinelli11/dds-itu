public class ConectorMQTT implements Conector {
    private final String direccion;
    private boolean conectado;
    public ConectorMQTT(String direccion) { this.direccion = direccion; }
    public void iniciar() { conectado = true; System.out.println("MQTT iniciado en " + direccion); }
    public void leer() {
        if (!conectado) throw new IllegalStateException("Conector cerrado");
        System.out.println("MQTT: lectura simulada");
    }
    public void close() { conectado = false; System.out.println("MQTT cerrado"); }
}
