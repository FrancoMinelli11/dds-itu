final class Conexion {
    private static final Conexion INSTANCIA = new Conexion();
    private boolean activa;
    private Conexion() {
        activa = true;
        System.out.println("Conexion fisica simulada abierta");
    }
    public static Conexion obtenerInstancia() {
        return INSTANCIA;
    }
    public synchronized void consultar(String sql) {
        comprobar();
        System.out.println("Consulta: " + sql);
    }
    public synchronized void actualizar(String sql) {
        comprobar();
        System.out.println("Actualizacion: " + sql);
    }
    public synchronized boolean estaActiva() {
        return activa;
    }
    public synchronized void cerrar() {
        activa = false;
    }
    private void comprobar() {
        if (!activa) throw new IllegalStateException("Conexion cerrada");
    }
}
