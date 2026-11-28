public class Main {
    public static void main(String[] args) {
        CreadorInterfaz[] modos = {new CreadorEscritorio(), new CreadorMovil()};
        for (CreadorInterfaz modo : modos) {
            Componente boton = modo.crearBoton();
            Componente segundo = modo.crearEtiqueta();
            boton.renderizar();
            segundo.renderizar();
            boton.interactuar("clic");
            segundo.interactuar("texto de ejemplo");
        }
    }
}
