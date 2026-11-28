public class Main {
    public static void main(String[] args) throws Exception {
        MonitorRed red = new MonitorRed();
        red.suscribir(new IconoRed());
        red.suscribir(new BarraEstado());
        red.cambiarEstado("Conectado");
        red.cambiarEstado("Intermitente");
        red.cambiarEstado("Desconectado");
    }
}
