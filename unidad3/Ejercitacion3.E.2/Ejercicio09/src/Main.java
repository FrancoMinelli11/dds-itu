public class Main {
    public static void main(String[] args) {
        Registro registro = new Registro();
        registro.registrar("ModBus", new CreadorModBus());
        registro.registrar("I2C", new CreadorI2C());
        registro.registrar("SPI", new CreadorSPI());
        for (String protocolo : new String[]{"ModBus", "I2C", "SPI"}) {
            try (Conector conector = registro.crear(protocolo, "12", "clave-ejemplo")) {
                conector.leer();
            }
            System.out.println("Iniciados: " + registro.cantidad(protocolo));
        }
        try { registro.crear("ModBus", "", ""); }
        catch (IllegalArgumentException e) { System.out.println("Configuración inválida rechazada"); }
    }
}
