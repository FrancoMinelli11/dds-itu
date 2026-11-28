public class Procesador {
    private final Importador servicio;
    public Procesador(CreadorImportador creador) { servicio = creador.crear(); }
    public void procesar(String datos) { servicio.leer(datos); }
}
