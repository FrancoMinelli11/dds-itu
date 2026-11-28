public class Main {
    public static void main(String[] args) {
        CreadorFactura uno = new CreadorFacturaPDF();
        CreadorFactura dos = new CreadorTicket();
        uno.emitir("Venta de libros", 1000);
        dos.emitir("Venta de libros", 1000);
        try { uno.emitir("Dato inválido", -1); }
        catch (IllegalArgumentException e) { System.out.println("Datos inválidos rechazados"); }
    }
}
