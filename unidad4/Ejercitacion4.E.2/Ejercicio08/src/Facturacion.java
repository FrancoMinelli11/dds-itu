public class Facturacion implements ObservadorInventario {
    @Override
    public void actualizar(String producto, int stock) {
        System.out.println("Facturación: venta de " + producto + ", stock " + stock);
    }
}
