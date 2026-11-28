public class Estadisticas implements ObservadorTarea {
    @Override
    public void actualizar(String nombre, String estado) {
        System.out.println("Estadísticas: tarea " + nombre + " cambió a " + estado);
    }
}
