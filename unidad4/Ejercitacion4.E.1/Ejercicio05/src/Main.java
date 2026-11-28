public class Main {
    public static void main(String[] args) throws Exception {
        SensorHumo piso1 = new SensorHumo("Piso 1");
        SensorHumo piso2 = new SensorHumo("Piso 2");
        CentralAlarmas central = new CentralAlarmas();
        piso1.suscribir(central);
        piso2.suscribir(central);
        piso1.suscribir(new Rociadores());
        piso1.suscribir(new Conserjeria());
        piso1.detectarHumo();
        piso2.detectarHumo();
    }
}
