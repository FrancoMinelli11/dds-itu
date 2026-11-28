public class CreadorTicket extends CreadorFactura {
    protected Factura crear() { return new Ticket(); }
}
