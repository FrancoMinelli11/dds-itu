public abstract class CreadorEnvio {
    protected abstract Envio crearEnvio();
    public Envio crear(String destino, double peso, double distancia) {
        if (destino == null || destino.isBlank() || !Double.isFinite(peso) || peso <= 0 || !Double.isFinite(distancia) || distancia < 0) throw new IllegalArgumentException("Datos de envío inválidos");
        return crearEnvio();
    }
}
