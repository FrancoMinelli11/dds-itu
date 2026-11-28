import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Registro r=Registro.obtenerInstancia();
        r.registrar("I1",Tipo.ENTRADA,50,"Deposito");
        r.registrar("I1",Tipo.SALIDA,10,"Consultorios");
        r.registrar("I1",Tipo.SALIDA,5,"Laboratorio");
        r.historial().forEach(System.out::println);
        System.out.println("Saldo: " + r.saldo("I1"));
        System.out.println("Laboratorio: " + r.filtrar("I1","Laboratorio"));
        try {
            r.registrar("I1",Tipo.SALIDA,100,"Laboratorio");
        } catch (IllegalArgumentException e) {
            System.out.println("Salida sin stock rechazada");
        }
    }
}
