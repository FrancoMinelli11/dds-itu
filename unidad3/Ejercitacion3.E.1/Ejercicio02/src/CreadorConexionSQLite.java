public class CreadorConexionSQLite extends CreadorConexion {
    @Override
    public Conexion crear() {
        return new ConexionSQLite();
    }
}
