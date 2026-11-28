public class ServicioAlertas {
    private final Notificacion canal;
    public ServicioAlertas(CreadorNotificacion creador) { canal = creador.crear(); }
    public void avisar(String mensaje) { canal.enviar(mensaje); }
}
