public class Conserjeria implements ObservadorHumo {
    @Override
    public void actualizar(String ubicacion) {
        System.out.println("Conserjería avisada: " + ubicacion);
    }
}
