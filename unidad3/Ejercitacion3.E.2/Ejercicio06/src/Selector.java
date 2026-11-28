public class Selector {
    public static CreadorEnvio seleccionar(String tipo) {
        if ("postal".equalsIgnoreCase(tipo)) return new CreadorPostal();
        if ("expreso".equalsIgnoreCase(tipo)) return new CreadorExpreso();
        if ("retiro".equalsIgnoreCase(tipo)) return new CreadorRetiro();
        throw new IllegalArgumentException("Transporte desconocido");
    }
}
