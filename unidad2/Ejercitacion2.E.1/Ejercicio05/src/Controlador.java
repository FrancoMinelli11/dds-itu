enum Controlador {
    INSTANCIA;
    private boolean disponible = true;
    public synchronized boolean disponible() {
        return disponible;
    }
    public synchronized void enviar(String comando) {
        if (!disponible) throw new IllegalStateException("Dispositivo ocupado");
        disponible = false;
        try {
            System.out.println("Comando enviado al puerto simulado: " + comando);
        } finally {
            disponible = true;
        }
    }
    public synchronized String estado() {
        return disponible ? "Disponible" : "Ocupado";
    }
}
