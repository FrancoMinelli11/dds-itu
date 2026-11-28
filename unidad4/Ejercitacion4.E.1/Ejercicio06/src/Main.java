public class Main {
    public static void main(String[] args) throws Exception {
        Accion activo = new Accion("Acción ABC", 100);
        activo.suscribir(new Grafico());
        activo.suscribir(new Tabla());
        activo.suscribir(new AlertaVolatilidad());
        activo.actualizarPrecio(110);
        activo.actualizarPrecio(112);
    }
}
