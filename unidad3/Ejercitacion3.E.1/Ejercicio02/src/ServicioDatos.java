public class ServicioDatos {
    private final CreadorConexion creador;
    public ServicioDatos(CreadorConexion creador) { this.creador = creador; }
    public void mostrarDatos() { creador.crear().consultar("SELECT * FROM usuarios"); }
}
