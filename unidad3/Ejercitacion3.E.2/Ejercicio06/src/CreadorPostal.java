public class CreadorPostal extends CreadorEnvio {
    protected Envio crearEnvio() { return new Postal(); }
}
