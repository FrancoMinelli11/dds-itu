public class CreadorConexionPostgreSQL extends CreadorConexion {
    @Override
    public Conexion crear() {
        return new ConexionPostgreSQL();
    }
}
