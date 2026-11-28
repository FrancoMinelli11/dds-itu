public class Main {
    public static void main(String[] args) throws Exception {
        CreadorDocumento texto = new CreadorTextoPlano();
        CreadorDocumento enriquecido = new CreadorTextoEnriquecido();
        texto.crear().abrir();
        enriquecido.crear().abrir();
    }
}
