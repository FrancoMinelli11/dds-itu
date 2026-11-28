public class PantallaPasillo implements ObservadorTemperatura {
    @Override
    public void actualizar(double temperatura) {
        System.out.println("Pantalla del pasillo: " + temperatura + " °C");
    }
}
