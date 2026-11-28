public class Main {
    public static void main(String[] args) {
        ServicioPago pasarela = Pasarela.obtenerInstancia();
        new Tienda(pasarela).comprar(1250);
        ServicioPago doble = importe -> {
            System.out.println("Pago de prueba: " + importe);
            return true;
        } ;
        System.out.println("Prueba aislada: " + new Tienda(doble).comprar(10));
    }
}
