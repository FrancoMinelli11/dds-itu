public class CreadorTransferencia extends CreadorPago {
    protected Pago crearPago() { return new Transferencia(); }
}
