public class Main {
    public static void main(String[] args) throws InterruptedException {
        GestorRiesgo gestor = new GestorRiesgo();
        gestor.suscribir(new SistemaRegulatorio("Prevención de lavado", false));
        gestor.suscribir(new SistemaRegulatorio("Análisis legal", true));
        gestor.suscribir(new SistemaRegulatorio("Organismos regulatorios", false));
        Thread primero = new Thread(() -> gestor.cambiarRiesgo("Cuenta A", "ALTO"));
        Thread segundo = new Thread(() -> gestor.cambiarRiesgo("Cuenta B", "MEDIO"));
        primero.start();
        segundo.start();
        primero.join();
        segundo.join();
        System.out.println("Auditoría:");
        gestor.getAuditoria().forEach(System.out::println);
    }
}
