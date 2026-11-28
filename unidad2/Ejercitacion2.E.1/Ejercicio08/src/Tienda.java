final class Tienda {
    private final ServicioPago servicio;
    Tienda(ServicioPago servicio) {
        this.servicio = java.util.Objects.requireNonNull(servicio);
    }
    boolean comprar(double importe) {
        return servicio.pagar(importe);
    }
}
