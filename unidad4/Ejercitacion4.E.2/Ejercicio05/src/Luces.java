public class Luces implements ObservadorLuz {
    @Override
    public void actualizar(int luminosidad) {
        System.out.println(luminosidad >= 70 ? "Luces: atenuar" : "Luces: iluminación normal");
    }
}
