public class CreadorGuerrero extends CreadorPersonaje {
    public Personaje crear() {
        return new Personaje("Guerrero", 150, 25, 20, "Espada");
    }
}
