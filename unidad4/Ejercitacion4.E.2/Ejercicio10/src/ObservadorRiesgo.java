public interface ObservadorRiesgo {
    String getNombre();
    void procesar(String cuenta, String nivel);
}
