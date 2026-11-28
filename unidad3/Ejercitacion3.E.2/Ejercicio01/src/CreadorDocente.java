public class CreadorDocente extends CreadorPerfil {
    @Override
    public Perfil crear() {
        return new Docente();
    }
}
