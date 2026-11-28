public class CreadorMovil extends CreadorInterfaz {
    public Componente crearBoton() { return new BotonMovil(); }
    public Componente crearCampoTexto() { return new CampoTextoMovil(); }
}
