import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Logger log = Logger.obtenerInstancia();
        log.registrar(Nivel.INFO,"Aplicacion iniciada");
        log.registrar(Nivel.WARNING,"Espacio reducido");
        log.registrar(Nivel.ERROR,"Operacion fallida");
    }
}
