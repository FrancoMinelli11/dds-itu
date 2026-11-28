public class Main {
    public static void main(String[] args) throws Exception {
        Empleado empleado = new Empleado("Ana");
        AuditorConsola consola = new AuditorConsola();
        AuditorArchivo archivo = new AuditorArchivo();
        empleado.suscribir(consola);
        empleado.suscribir(archivo);
        empleado.modificarPuesto("Analista");
        empleado.desuscribir(archivo);
        empleado.modificarPuesto("Coordinadora");
    }
}
