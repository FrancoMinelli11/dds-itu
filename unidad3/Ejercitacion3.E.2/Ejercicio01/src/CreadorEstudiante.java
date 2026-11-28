public class CreadorEstudiante extends CreadorPerfil {
    @Override
    public Perfil crear() {
        return new Estudiante();
    }
}
