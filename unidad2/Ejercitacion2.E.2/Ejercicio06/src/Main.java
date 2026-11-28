import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("Antes de solicitar la configuracion");
        Configuracion recepcion=Configuracion.obtenerInstancia();
        Configuracion consultorios=Configuracion.obtenerInstancia();
        System.out.println("Recepcion: " + recepcion);
        recepcion.configurar("Hospital Municipal",LocalTime.of(7,0),LocalTime.of(20,0),20);
        System.out.println("Consultorios: " + consultorios);
        System.out.println("Misma instancia: " + (recepcion==consultorios));
    }
}
