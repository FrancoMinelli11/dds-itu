public class Usuario implements Observador {
    private final String nombre;
    public Usuario(String nombre) { this.nombre = nombre; }
    public void recibir(Video publicacion) {
        System.out.println(nombre + " recibe " + publicacion.getClave() + ": " + publicacion.getTitulo());
    }
}
