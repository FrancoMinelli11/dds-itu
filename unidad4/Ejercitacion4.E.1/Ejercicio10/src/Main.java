public class Main {
    public static void main(String[] args) throws InterruptedException {
        GestorRiesgo gestor = new GestorRiesgo();
        gestor.suscribir(new SistemaRegulatorio("Cumplimiento legal", false));
        gestor.suscribir(new SistemaRegulatorio("Prevención de lavado", true));
        gestor.suscribir(new SistemaRegulatorio("Reportes regulatorios", false));
        Thread primero = new Thread(() -> gestor.cambiarRiesgo("Cliente A", "ALTO"));
        Thread segundo = new Thread(() -> gestor.cambiarRiesgo("Cliente B", "MEDIO"));
        primero.start();
        segundo.start();
        primero.join();
        segundo.join();
        System.out.println("Auditoría:");
        gestor.getAuditoria().forEach(System.out::println);
    }
}
