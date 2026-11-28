public class Main {
    public static void main(String[] args) {
        Modulo prestamos = new Modulo(), consultas = new Modulo();
        System.out.println("Prestamos: " + prestamos.configuracion);
        prestamos.configuracion.configurar("Biblioteca Municipal",5,14);
        System.out.println("Consultas: " + consultas.configuracion);
        System.out.println("Misma instancia: " + (prestamos.configuracion == consultas.configuracion));
        try {
            consultas.configuracion.configurar("",0,0);
        } catch (IllegalArgumentException e) {
            System.out.println("Configuracion invalida rechazada");
        }
    }
}
