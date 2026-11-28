public class Enemigo {
    private final String tipo;
    private final int vida;
    private final int ataque;
    private final int velocidad;
    private final String tactica;

    public Enemigo(String tipo, int vida, int ataque, int velocidad, String tactica) {
        this.tipo = tipo;
        this.vida = vida;
        this.ataque = ataque;
        this.velocidad = velocidad;
        this.tactica = tactica;
    }

    public void mostrar() {
        System.out.println(tipo + " | vida: " + vida + " | ataque: " + ataque + " | velocidad: " + velocidad + " | tactica: " + tactica);
    }
}
