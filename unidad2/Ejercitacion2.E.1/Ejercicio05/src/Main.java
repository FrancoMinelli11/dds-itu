public class Main {
    public static void main(String[] args) {
        Controlador a = Controlador.INSTANCIA, b = Controlador.INSTANCIA;
        if (a.disponible()) a.enviar("MOVER");
        System.out.println("Estado: " + b.estado());
        System.out.println("Misma instancia: " + (a == b));
    }
}
