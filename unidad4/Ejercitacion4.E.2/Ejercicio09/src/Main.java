public class Main {
    public static void main(String[] args) {
        try (BusEventos bus = new BusEventos()) {
            bus.suscribir("CRITICA", new Servicio("Servicio A"));
            bus.suscribir("CRITICA", evento -> { throw new IllegalStateException("fallo simulado"); });
            bus.suscribir("CRITICA", new Servicio("Servicio B"));
            bus.suscribir("AVISO", new Servicio("Otro servicio"));
            bus.publicar(new Evento("CRITICA", "CPU al 90%")).join();
            bus.publicar(new Evento("AVISO", "Segundo evento")).join();
        }
    }
}
