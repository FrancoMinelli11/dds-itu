public class Main {
    public static void main(String[] args) throws Exception {
        Inventario inventario = new Inventario("Mouse", 20);
        inventario.suscribir(new Facturacion());
        inventario.suscribir(new Estadisticas());
        inventario.vender(3);
    }
}
