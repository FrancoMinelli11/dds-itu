public class Procesador {
    private final Compresor servicio;
    public Procesador(CreadorCompresor creador) { servicio = creador.crear(); }
    public void procesar(String datos) { servicio.comprimir(datos); }
}
