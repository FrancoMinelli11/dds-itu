public class CreadorExpreso extends CreadorEnvio {
    protected Envio crearEnvio() { return new Expreso(); }
}
