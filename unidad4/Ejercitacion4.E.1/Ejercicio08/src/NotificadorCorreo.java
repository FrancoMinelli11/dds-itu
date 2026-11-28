public class NotificadorCorreo implements ObservadorTarea {
    @Override
    public void actualizar(String nombre, String estado) {
        System.out.println("Correo simulado: " + nombre + " está " + estado);
    }
}
