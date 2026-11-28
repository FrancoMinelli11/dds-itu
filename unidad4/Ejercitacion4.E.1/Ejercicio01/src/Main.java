public class Main {
    public static void main(String[] args) throws Exception {
        SensorTemperatura sensor = new SensorTemperatura();
        PantallaPrincipal principal = new PantallaPrincipal();
        PantallaPasillo pasillo = new PantallaPasillo();
        sensor.suscribir(principal);
        sensor.suscribir(pasillo);
        sensor.cambiarTemperatura(23.5);
        sensor.desuscribir(pasillo);
        sensor.cambiarTemperatura(24.0);
    }
}
