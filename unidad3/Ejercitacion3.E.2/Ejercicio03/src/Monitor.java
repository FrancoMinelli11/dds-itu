public class Monitor {
    private final Alerta alerta;
    public Monitor(CreadorAlerta creador) { alerta = creador.crear(); }
    public void avisar(String mensaje) { alerta.enviar(mensaje); }
}
