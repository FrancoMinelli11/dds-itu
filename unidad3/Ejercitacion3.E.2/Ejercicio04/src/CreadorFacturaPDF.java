public class CreadorFacturaPDF extends CreadorFactura {
    protected Factura crear() { return new FacturaPDF(); }
}
