public class Ventana implements OyenteClic {
    @Override
    public void actualizar(String nombre) {
        System.out.println("Ventana: se pulsó " + nombre);
    }
}
