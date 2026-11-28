public interface ObservadorRiesgo {
    String getNombre();
    void procesar(String cliente, String nivel);
}
