public class CreadorSoldado extends CreadorEnemigo {
    public Enemigo crear() {
        return new Enemigo("Soldado", 100, 20, 4, "Cobertura");
    }
}
