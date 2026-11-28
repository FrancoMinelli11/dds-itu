public class Main {
    public static void main(String[] args) throws Exception {
        String motor = "PostgreSQL";
        CreadorConexion creador = SelectorConexion.seleccionar(motor);
        ServicioDatos servicio = new ServicioDatos(creador);
        servicio.mostrarDatos();
    }
}
