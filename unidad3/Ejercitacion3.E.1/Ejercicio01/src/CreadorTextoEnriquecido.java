public class CreadorTextoEnriquecido extends CreadorDocumento {
    @Override
    public Documento crear() {
        return new TextoEnriquecido();
    }
}
