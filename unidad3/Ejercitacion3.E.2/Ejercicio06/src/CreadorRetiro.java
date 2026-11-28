public class CreadorRetiro extends CreadorEnvio {
    protected Envio crearEnvio() { return new Retiro(); }
}
