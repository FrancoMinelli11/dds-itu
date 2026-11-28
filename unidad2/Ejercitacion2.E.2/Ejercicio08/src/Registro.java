import java.time.LocalDateTime;
import java.util.*;

final class Registro {
    private static final Registro INSTANCIA = new Registro();
    private final List<Movimiento> movimientos = new ArrayList<>();
    private Registro() {
    }
    static Registro obtenerInstancia() {
        return INSTANCIA;
    }
    void registrar(String codigo, Tipo tipo, int cantidad, String sector) {
        if (codigo==null || sector==null || tipo==null || cantidad<=0 || (tipo==Tipo.SALIDA && cantidad>saldo(codigo))) throw new IllegalArgumentException("Movimiento invalido");
        movimientos.add(new Movimiento(codigo,tipo,cantidad,sector,LocalDateTime.now()));
    }
    int saldo(String codigo) {
        return movimientos.stream().filter(m -> m.codigo().equals(codigo)).mapToInt(m -> m.tipo()==Tipo.ENTRADA ? m.cantidad() : -m.cantidad()).sum();
    }
    List<Movimiento> historial() {
        return List.copyOf(movimientos);
    }
    List<Movimiento> filtrar(String codigo, String sector) {
        return movimientos.stream().filter(m -> (codigo==null || m.codigo().equals(codigo)) && (sector==null || m.sector().equals(sector))).toList();
    }
}
