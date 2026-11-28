public class CreadorTextoPlano extends CreadorDocumento {
    @Override
    public Documento crear() {
        return new TextoPlano();
    }
}
