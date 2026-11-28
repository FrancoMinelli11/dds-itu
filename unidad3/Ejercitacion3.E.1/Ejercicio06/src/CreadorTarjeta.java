public class CreadorTarjeta extends CreadorPago {
    protected Pago crearPago() { return new Tarjeta(); }
}
