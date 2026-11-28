public class Personaje {
    private final String tipo;
    private final int vida;
    private final int ataque;
    private final int defensa;
    private final String arma;

    public Personaje(String tipo, int vida, int ataque, int defensa, String arma) {
        this.tipo = tipo;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.arma = arma;
    }

    public void mostrar() {
        System.out.println(tipo + " | vida: " + vida + " | ataque: " + ataque + " | defensa: " + defensa + " | arma: " + arma);
    }
}
