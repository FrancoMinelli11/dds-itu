public class Main {
    public static void main(String[] args) throws Exception {
        ServicioAlertas correo = new ServicioAlertas(new CreadorCorreo());
        ServicioAlertas sms = new ServicioAlertas(new CreadorSMS());
        correo.avisar("Bienvenido");
        sms.avisar("Código de acceso");
    }
}
