public class Main {
    public static void main(String[] args) {
        Selector selector = new Selector();
        for (String formato : new String[]{"ZIP", "TAR", "GZ"}) {
            Procesador procesador = new Procesador(selector.seleccionar(formato));
            procesador.procesar("datos de ejemplo");
        }
    }
}
