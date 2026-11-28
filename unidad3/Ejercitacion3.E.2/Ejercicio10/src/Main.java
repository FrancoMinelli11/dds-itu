public class Main {
    public static void main(String[] args) {
        Solicitud solicitud = new Solicitud("Ana Ejemplo", "ABC-123", "Parcela 101");
        CreadorTitulo creador = new CreadorNorte();
        Titulo documento = creador.crear(solicitud);
        System.out.println(documento.getContenido());
        System.out.println("Código de ejemplo: " + documento.getCodigo());
        System.out.println("Firma RSA generada: " + !documento.getFirma().isEmpty());
        try { creador.crear(new Solicitud("", "", "Parcela 101")); }
        catch (IllegalArgumentException e) { System.out.println("Solicitud incompleta rechazada"); }
    }
}
