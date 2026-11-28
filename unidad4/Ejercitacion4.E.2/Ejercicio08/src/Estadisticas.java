public class Estadisticas implements ObservadorInventario {
    @Override
    public void actualizar(String producto, int stock) {
        System.out.println("Estadísticas: " + producto + ", stock " + stock);
    }
}
