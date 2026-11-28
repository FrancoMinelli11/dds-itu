public class SelectorConexion {
    public static CreadorConexion seleccionar(String motor) {
        if ("SQLite".equalsIgnoreCase(motor)) return new CreadorConexionSQLite();
        if ("PostgreSQL".equalsIgnoreCase(motor)) return new CreadorConexionPostgreSQL();
        throw new IllegalArgumentException("Motor desconocido");
    }
}
