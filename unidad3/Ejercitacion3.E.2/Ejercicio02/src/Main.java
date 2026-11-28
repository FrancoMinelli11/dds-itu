public class Main {
    public static void main(String[] args) {
        new GestorArchivos(Selector.seleccionar("local")).probar();
        new GestorArchivos(Selector.seleccionar("nube")).probar();
    }
}
