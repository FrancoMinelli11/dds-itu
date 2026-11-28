public class Main {
    public static void main(String[] args) {
        GestorTema vista1 = GestorTema.obtenerInstancia(), vista2 = GestorTema.obtenerInstancia();
        System.out.println("Vista 1: " + vista1.colores());
        vista1.cambiar(Tema.OSCURO);
        System.out.println("Vista 2: " + vista2.consultar() + " - " + vista2.colores());
    }
}
