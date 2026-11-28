import java.io.*;
import java.util.*;

class Configuracion {
    private static final Configuracion INSTANCIA = new Configuracion();
    private final Properties datos = new Properties();
    private Configuracion() {
        try (InputStream in = Configuracion.class.getResourceAsStream("/configuracion.properties")) {
            if (in == null) {
                throw new IllegalStateException("No se encontró configuracion.properties");
            }
            datos.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo cargar configuracion.properties", e);
        }
    }
    public static Configuracion obtenerInstancia() {
        return INSTANCIA;
    }
    public String consultar(String clave) {
        return datos.getProperty(clave);
    }
}
