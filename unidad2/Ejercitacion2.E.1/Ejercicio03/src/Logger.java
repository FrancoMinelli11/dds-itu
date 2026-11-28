import java.time.LocalDateTime;

final class Logger {
    private static final Logger INSTANCIA = new Logger();
    private Logger() {
    }
    public static Logger obtenerInstancia() {
        return INSTANCIA;
    }
    public synchronized void registrar(Nivel nivel, String mensaje) {
        System.out.println(LocalDateTime.now() + " [" + nivel + "] " + mensaje);
    }
}
