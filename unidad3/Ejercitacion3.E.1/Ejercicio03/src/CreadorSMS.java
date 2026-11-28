public class CreadorSMS extends CreadorNotificacion {
    @Override
    public Notificacion crear() {
        return new SMS();
    }
}
