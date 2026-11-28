import java.util.*;

public class Numero {
    private final int valor;
    private final String terminal;

    public Numero(int valor, String terminal) {
        this.valor = valor;
        this.terminal = terminal;
    }

    public int valor() {
        return valor;
    }

    public String terminal() {
        return terminal;
    }

    @Override
    public String toString() {
        return "Numero[valor=" + valor + ", terminal=" + terminal + "]";
    }
}
