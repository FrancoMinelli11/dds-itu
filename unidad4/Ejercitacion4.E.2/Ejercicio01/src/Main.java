public class Main {
    public static void main(String[] args) throws Exception {
        Boton boton = new Boton("Guardar");
        boton.suscribir(new Ventana());
        boton.suscribir(new RegistroClic());
        boton.hacerClic();
    }
}
