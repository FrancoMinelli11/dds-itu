public class Main {
    public static void main(String[] args) throws Exception {
        Divisa activo = new Divisa("Dólar", 100);
        activo.suscribir(new GraficoTendencia());
        activo.suscribir(new TablaConversion());
        activo.suscribir(new AlarmaLimite());
        activo.actualizarPrecio(110);
        activo.actualizarPrecio(112);
        Divisa euro = new Divisa("Euro", 120);
        euro.suscribir(new TablaConversion());
        euro.actualizarPrecio(126);
    }
}
