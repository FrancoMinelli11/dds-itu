public class Selector {
    public static CreadorAlmacenamiento seleccionar(String tipo) {
        if ("local".equalsIgnoreCase(tipo)) return new CreadorLocal();
        if ("nube".equalsIgnoreCase(tipo)) return new CreadorNube();
        throw new IllegalArgumentException("Almacenamiento desconocido");
    }
}
