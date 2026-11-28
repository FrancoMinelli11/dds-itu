public class Marketing implements ObservadorStock {
    @Override
    public void actualizar(String nombre, int stock) {
        System.out.println("Marketing: revisar campaña de " + nombre + ", quedan " + stock);
    }
}
