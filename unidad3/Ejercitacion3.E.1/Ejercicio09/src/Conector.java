public interface Conector extends AutoCloseable {
    void iniciar();
    void leer();
    void close();
}
