import java.util.*;

final class Cache {
    private final Map<String,String> datos = new HashMap<>();
    private Cache() {
    }
    private static class Contenedor {
        private static final Cache INSTANCIA = new Cache();
    }
    public static Cache obtenerInstancia() {
        return Contenedor.INSTANCIA;
    }
    public synchronized void guardar(String clave, String valor) {
        datos.put(Objects.requireNonNull(clave), Objects.requireNonNull(valor));
    }
    public synchronized String obtener(String clave) {
        return datos.get(clave);
    }
    public synchronized boolean existe(String clave) {
        return datos.containsKey(clave);
    }
    public synchronized boolean actualizar(String clave, String valor) {
        if (!datos.containsKey(clave)) return false;
        datos.put(clave, Objects.requireNonNull(valor));
        return true;
    }
    public synchronized boolean eliminar(String clave) {
        return datos.remove(clave) != null;
    }
}
