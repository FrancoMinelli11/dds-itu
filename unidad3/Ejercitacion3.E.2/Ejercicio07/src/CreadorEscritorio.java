public class CreadorEscritorio extends CreadorInterfaz {
    public Componente crearBoton() { return new BotonEscritorio(); }
    public Componente crearEtiqueta() { return new EtiquetaEscritorio(); }
}
