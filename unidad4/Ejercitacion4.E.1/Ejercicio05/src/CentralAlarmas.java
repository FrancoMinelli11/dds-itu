public class CentralAlarmas implements ObservadorHumo {
    @Override
    public void actualizar(String ubicacion) {
        System.out.println("Alarma activada en " + ubicacion);
    }
}
