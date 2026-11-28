public class Main {
    public static void main(String[] args) throws Exception {
        CreadorPerfil creadorEstudiante = new CreadorEstudiante();
        CreadorPerfil creadorDocente = new CreadorDocente();
        System.out.println(creadorEstudiante.crear().descripcion());
        System.out.println(creadorDocente.crear().descripcion());
    }
}
