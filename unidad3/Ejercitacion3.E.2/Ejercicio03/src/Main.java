public class Main {
    public static void main(String[] args) {
        new Monitor(new CreadorConsola()).avisar("CPU elevada");
        new Monitor(new CreadorArchivo()).avisar("Memoria elevada");
        System.out.println("Alerta guardada en alertas.log");
    }
}
