public class Rociadores implements ObservadorHumo {
    @Override
    public void actualizar(String ubicacion) {
        System.out.println("Rociadores activados en " + ubicacion);
    }
}
