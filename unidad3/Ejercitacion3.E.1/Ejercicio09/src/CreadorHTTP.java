public class CreadorHTTP extends CreadorConector {
    public Conector crear(String direccion, String clave) {
        if (direccion == null || direccion.isBlank() || clave == null || clave.isBlank()) throw new IllegalArgumentException("Configuración inválida para HTTP");
        try { return new ConectorHTTP(direccion); }
        catch (RuntimeException e) { throw new IllegalStateException("No se pudo crear HTTP", e); }
    }
}
