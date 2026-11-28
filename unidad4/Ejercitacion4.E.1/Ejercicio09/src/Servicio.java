public class Servicio implements ObservadorEvento {
    private final String nombre;
    public Servicio(String nombre) { this.nombre = nombre; }
    public void recibir(Evento evento) {
        System.out.println(nombre + " recibió " + evento.getTipo() + ": " + evento.getDatos());
    }
}
