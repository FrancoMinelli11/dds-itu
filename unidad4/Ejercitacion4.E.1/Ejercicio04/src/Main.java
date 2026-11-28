public class Main {
    public static void main(String[] args) throws Exception {
        Producto producto = new Producto("Teclado", 10, 5);
        producto.suscribir(new Compras());
        producto.suscribir(new Marketing());
        producto.vender(3);
        producto.vender(4);
    }
}
