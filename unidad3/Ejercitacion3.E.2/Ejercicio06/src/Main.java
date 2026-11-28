public class Main {
    public static void main(String[] args) {
        for (String tipo : new String[]{"postal", "expreso", "retiro"}) {
            Envio envio = Selector.seleccionar(tipo).crear("Mendoza", 2, 20);
            System.out.println(envio.calcular(2, 20));
        }
        try { Selector.seleccionar("postal").crear("", 2, 20); }
        catch (IllegalArgumentException e) { System.out.println("Destino inválido rechazado"); }
    }
}
