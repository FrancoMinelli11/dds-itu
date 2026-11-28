final class GestorTema {
    private static final GestorTema INSTANCIA = new GestorTema();
    private Tema tema = Tema.CLARO;
    private GestorTema() {
    }
    public static GestorTema obtenerInstancia() {
        return INSTANCIA;
    }
    public synchronized void cambiar(Tema nuevo) {
        tema = java.util.Objects.requireNonNull(nuevo);
    }
    public synchronized Tema consultar() {
        return tema;
    }
    public synchronized String colores() {
        return tema == Tema.CLARO ? "fondo blanco, texto negro" : "fondo negro, texto blanco";
    }
}
