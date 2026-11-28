public class Main {
    public static void main(String[] args) {
        double monto = 1000;
        for (String tipo : new String[]{"tarjeta", "transferencia", "monedero"}) {
            Pago pago = Selector.seleccionar(tipo).crear(monto);
            System.out.println(pago.cobrar(monto));
        }
        try { Selector.seleccionar("tarjeta").crear(0); }
        catch (IllegalArgumentException e) { System.out.println("Monto inválido rechazado"); }
    }
}
