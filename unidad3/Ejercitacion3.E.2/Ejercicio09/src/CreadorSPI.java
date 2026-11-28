public class CreadorSPI extends CreadorConector {
    public Conector crear(String direccion, String clave) {
        if (direccion == null || direccion.isBlank() || !direccion.matches("[0-9]+") || clave == null || clave.isBlank()) throw new IllegalArgumentException("Configuración inválida para SPI");
        try { return new ConectorSPI(direccion); }
        catch (RuntimeException e) { throw new IllegalStateException("No se pudo crear SPI", e); }
    }
}
