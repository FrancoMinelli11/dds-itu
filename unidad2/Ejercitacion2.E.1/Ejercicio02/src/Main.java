public class Main {
    public static void main(String[] args) {
        Conexion a = Conexion.obtenerInstancia(), b = Conexion.obtenerInstancia();
        a.consultar("SELECT * FROM usuarios");
        b.actualizar("UPDATE usuarios SET activo = true");
        System.out.println("Misma conexion: " + (a == b));
        a.cerrar();
        System.out.println("Activa: " + b.estaActiva());
    }
}
