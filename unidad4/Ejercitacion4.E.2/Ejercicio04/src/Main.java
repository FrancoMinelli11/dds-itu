public class Main {
    public static void main(String[] args) throws Exception {
        Producto producto = new Producto("Auriculares", 1000);
        producto.suscribir(new Correo());
        producto.suscribir(new PanelWeb());
        producto.cambiarPrecio(1200);
        producto.cambiarPrecio(900);
    }
}
