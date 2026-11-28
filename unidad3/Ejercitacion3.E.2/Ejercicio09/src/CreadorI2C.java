public class CreadorI2C extends CreadorConector {
    public Conector crear(String direccion, String clave) {
        if (direccion == null || direccion.isBlank() || !direccion.matches("[0-9]+") || clave == null || clave.isBlank()) throw new IllegalArgumentException("Configuración inválida para I2C");
        try { return new ConectorI2C(direccion); }
        catch (RuntimeException e) { throw new IllegalStateException("No se pudo crear I2C", e); }
    }
}
