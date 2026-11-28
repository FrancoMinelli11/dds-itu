public class CreadorCorreo extends CreadorNotificacion {
    @Override
    public Notificacion crear() {
        return new Correo();
    }
}
