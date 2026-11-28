public class Main {
    public static void main(String[] args) {
        Registro registro = new Registro();
        registro.registrar("MQTT", new CreadorMQTT());
        registro.registrar("HTTP", new CreadorHTTP());
        registro.registrar("CoAP", new CreadorCoAP());
        for (String protocolo : new String[]{"MQTT", "HTTP", "CoAP"}) {
            try (Conector conector = registro.crear(protocolo, "servidor-ejemplo", "clave-ejemplo")) {
                conector.leer();
            }
            System.out.println("Iniciados: " + registro.cantidad(protocolo));
        }
        try { registro.crear("MQTT", "", ""); }
        catch (IllegalArgumentException e) { System.out.println("Configuración inválida rechazada"); }
    }
}
