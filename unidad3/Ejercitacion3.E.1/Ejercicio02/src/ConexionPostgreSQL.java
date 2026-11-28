public class ConexionPostgreSQL implements Conexion {
    @Override
    public void consultar(String consulta) {
        System.out.println("PostgreSQL consulta: " + consulta);
    }
}
