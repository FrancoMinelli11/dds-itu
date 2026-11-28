public class GestorArchivos {
    private final Almacenamiento almacenamiento;
    public GestorArchivos(CreadorAlmacenamiento creador) { almacenamiento = creador.crear(); }
    public void probar() { almacenamiento.guardar("foto.txt", "contenido de ejemplo"); System.out.println(almacenamiento.recuperar("foto.txt")); }
}
