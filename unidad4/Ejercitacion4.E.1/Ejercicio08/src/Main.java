public class Main {
    public static void main(String[] args) throws Exception {
        Tarea tarea = new Tarea("Preparar informe");
        tarea.suscribir(new NotificadorCorreo());
        tarea.suscribir(new Estadisticas());
        tarea.cambiarEstado("terminada");
    }
}
