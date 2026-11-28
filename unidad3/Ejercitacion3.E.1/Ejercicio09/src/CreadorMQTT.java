public class CreadorMQTT extends CreadorConector {
    public Conector crear(String direccion, String clave) {
        if (direccion == null || direccion.isBlank() || clave == null || clave.isBlank()) throw new IllegalArgumentException("Configuración inválida para MQTT");
        try { return new ConectorMQTT(direccion); }
        catch (RuntimeException e) { throw new IllegalStateException("No se pudo crear MQTT", e); }
    }
}
