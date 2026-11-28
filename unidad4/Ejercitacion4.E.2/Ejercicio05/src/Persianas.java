public class Persianas implements ObservadorLuz {
    @Override
    public void actualizar(int luminosidad) {
        System.out.println(luminosidad >= 70 ? "Persianas: cerrar" : "Persianas: abrir");
    }
}
