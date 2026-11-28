public class PantallaPrincipal implements ObservadorTemperatura {
    @Override
    public void actualizar(double temperatura) {
        System.out.println("Pantalla principal: " + temperatura + " °C");
    }
}
