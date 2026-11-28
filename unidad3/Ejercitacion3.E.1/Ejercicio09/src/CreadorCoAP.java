public class CreadorCoAP extends CreadorConector {
    public Conector crear(String direccion, String clave) {
        if (direccion == null || direccion.isBlank() || clave == null || clave.isBlank()) throw new IllegalArgumentException("Configuración inválida para CoAP");
        try { return new ConectorCoAP(direccion); }
        catch (RuntimeException e) { throw new IllegalStateException("No se pudo crear CoAP", e); }
    }
}
