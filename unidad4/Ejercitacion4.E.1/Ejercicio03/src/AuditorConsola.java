public class AuditorConsola implements ObservadorAuditoria {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("Auditoría: " + mensaje);
    }
}
