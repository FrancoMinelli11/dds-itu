public class Main {
    public static void main(String[] args) {
        try (BusEventos bus = new BusEventos()) {
            bus.suscribir("PagoAprobado", new Servicio("Servicio A"));
            bus.suscribir("PagoAprobado", evento -> { throw new IllegalStateException("fallo simulado"); });
            bus.suscribir("PagoAprobado", new Servicio("Servicio B"));
            bus.suscribir("UsuarioRegistrado", new Servicio("Otro servicio"));
            bus.publicar(new Evento("PagoAprobado", "Pago de ejemplo")).join();
            bus.publicar(new Evento("UsuarioRegistrado", "Segundo evento")).join();
        }
    }
}
