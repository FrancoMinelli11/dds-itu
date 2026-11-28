public class Correo implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Correo: " + mensaje);
    }
}
