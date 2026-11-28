public class Selector {
    public static CreadorPago seleccionar(String tipo) {
        if ("tarjeta".equalsIgnoreCase(tipo)) return new CreadorTarjeta();
        if ("transferencia".equalsIgnoreCase(tipo)) return new CreadorTransferencia();
        if ("monedero".equalsIgnoreCase(tipo)) return new CreadorMonedero();
        throw new IllegalArgumentException("Medio desconocido");
    }
}
