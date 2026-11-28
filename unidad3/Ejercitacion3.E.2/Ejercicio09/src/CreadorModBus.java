public class CreadorModBus extends CreadorConector {
    public Conector crear(String direccion, String clave) {
        if (direccion == null || direccion.isBlank() || !direccion.matches("[0-9]+") || clave == null || clave.isBlank()) throw new IllegalArgumentException("Configuración inválida para ModBus");
        try { return new ConectorModBus(direccion); }
        catch (RuntimeException e) { throw new IllegalStateException("No se pudo crear ModBus", e); }
    }
}
