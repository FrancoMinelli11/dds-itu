public class ConexionSQLite implements Conexion {
    @Override
    public void consultar(String consulta) {
        System.out.println("SQLite consulta: " + consulta);
    }
}
