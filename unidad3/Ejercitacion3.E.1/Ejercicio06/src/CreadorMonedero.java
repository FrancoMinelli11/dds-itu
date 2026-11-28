public class CreadorMonedero extends CreadorPago {
    protected Pago crearPago() { return new Monedero(); }
}
