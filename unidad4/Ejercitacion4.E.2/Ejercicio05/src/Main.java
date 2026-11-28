public class Main {
    public static void main(String[] args) throws Exception {
        SensorLuz sensor = new SensorLuz();
        sensor.suscribir(new Persianas());
        sensor.suscribir(new Luces());
        sensor.cambiarLuminosidad(85);
        sensor.cambiarLuminosidad(30);
    }
}
