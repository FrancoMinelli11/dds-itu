public class Compras implements ObservadorStock {
    @Override
    public void actualizar(String nombre, int stock) {
        System.out.println("Compras: reponer " + nombre + ", quedan " + stock);
    }
}
